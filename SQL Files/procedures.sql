-- O procedura pentru a calcula pretul total al unui produs comandat pentru intrari mai vechi, existente inainte de crearea trigger-ului
DELIMITER //

CREATE PROCEDURE update_all_order_items_total_price()
BEGIN
  -- Update all order_items, setting total_price using the function
  UPDATE order_items
  SET total_price = calculate_total_price_per_product(id_comic, quantity);
END;
//

-- O procedura pentru a completa field-ul points_won si final_price din tabelul orders si care le adauga la punctele de fidelitate ale clientului
-- Daca punctele acumulate cu aceste noi depasesc 150 de puncte, atunci acestea vor fi consumate pentru o reducere de 15% asupra pretului final
DELIMITER //
CREATE PROCEDURE process_order(IN orderID INT)
BEGIN
  DECLARE clientID INT;
  DECLARE earned_points INT;
  DECLARE finalPrice DECIMAL(10,2);
  DECLARE total_fidelity INT;

  -- Gasim ID-ul clientului care a efectuat comanda
  SELECT id_client INTO clientID FROM orders WHERE id_order = orderID;

  -- Calculam valoarea numarului de puncte castigate
  SET earned_points = calculate_order_points(orderID);

  -- Actualizam field-ul points_won cu aceasta valoare
  UPDATE orders SET points_won = earned_points WHERE id_order = orderID;

  -- Adaugam punctele pentru client
  UPDATE clients 
  SET fidelity_points = COALESCE(fidelity_points, 0) + earned_points
  WHERE id_client = clientID;

  -- Verificam daca poate beneficia de un discount
  SELECT fidelity_points INTO total_fidelity FROM clients WHERE id_client = clientID;
  
  -- Stabilim valoarea pretului final acum iar daca exista o reducere o sa scadem 15% din valoare in clauza if-ului
  SET finalPrice = calculate_final_price_per_order(orderID);
  
  IF total_fidelity >= 150 THEN
    -- Aplicam discount
    UPDATE orders 
    SET discount = 'Yes'
    WHERE id_order = OrderID;
    
    -- Scadem 15% din pretul final
    SET finalPrice = 85/100 * finalPrice;

    -- Scadem 150 de puncte de fidelitate
    UPDATE clients 
    SET fidelity_points = fidelity_points - 150
    WHERE id_client = clientID;
  END IF;
  
  UPDATE orders
  SET final_price = finalPrice
  WHERE id_order = orderID;
END;
//

-- O procedura pentru a actualiza stocul unui produs mentionat dupa ID
DELIMITER //

CREATE PROCEDURE UpdateStockByComic(
  IN comicID INT, 
  IN qty INT, 
  OUT message VARCHAR(255)
)
BEGIN
  DECLARE comicExists INT;

  -- Verificăm dacă comic-ul există
  SELECT COUNT(*) INTO comicExists
  FROM comics
  WHERE id_comic = comicID;

  IF comicExists = 0 THEN
    SET message = CONCAT('Comic cu ID-ul ', comicID, ' nu există.');
  ELSE
    -- Actualizăm stocul
    UPDATE comics
    SET stock = stock + qty
    WHERE id_comic = comicID;

    SET message = CONCAT('Stoc actualizat: ', qty, ' unități adăugate la comic-ul cu ID-ul ', comicID, '.');
  END IF;
END;
//

-- O procedura care sa o apeleze pe cea anterioara (process_order) pentru fiecare comanda care exista la momentul de fata
DELIMITER //

CREATE PROCEDURE RunOnAllOrders()
BEGIN
	DECLARE max_id INT;
    DECLARE current_id INT DEFAULT 1;
    
    SELECT MAX(id_order) INTO max_id FROM orders;
    
    while current_id <= max_id DO
		-- Verificam sa nu cumva sa lucram cu un id inexistent
        IF EXISTS (SELECT 1 FROM orders WHERE id_order = current_id) THEN
			CALL process_order(current_id);
        END IF;
        
        SET current_id = current_id + 1;
	END while;
END;
//

DELIMITER ;

