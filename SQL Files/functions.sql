-- O functie pentru a calcula numarul total de puncte obtinute de un client in urma unei comenzi (`points_won` in tabela `orders`)
DELIMITER //
CREATE FUNCTION calculate_order_points(orderID INT)
RETURNS INT
DETERMINISTIC
BEGIN
	DECLARE totalPoints INT DEFAULT 0;
    DECLARE comicID INT;
    DECLARE qty INT;
    DECLARE done INT DEFAULT FALSE;
    DECLARE comicPoints INT;
    
    DECLARE cur CURSOR FOR
		SELECT id_comic, quantity FROM order_items WHERE id_order = orderID;
	
    DECLARE CONTINUE HANDLER FOR NOT FOUND SET done = TRUE;
    
    OPEN cur;
    read_loop: LOOP
		FETCH cur INTO comicID, qty;
		IF done THEN
			LEAVE read_loop;
		END IF;
        
		SELECT points INTO comicPoints FROM comics WHERE id_comic = comicID;
        SET totalPoints = totalPoints + comicPoints * qty;
	END LOOP;
    
    CLOSE cur;
    RETURN totalPoints;
END;
//

-- O functie pentru a calcula pretul total per produs comandat in tabela order_items
CREATE FUNCTION calculate_total_price_per_product(comicId INT, qty INT)
RETURNS DECIMAL(10,2)
DETERMINISTIC
BEGIN
  DECLARE comicPrice DECIMAL(10,2);

  SELECT price INTO comicPrice
  FROM comics
  WHERE id_comic = comicId;

  RETURN comicPrice * qty;
END;
//

-- O functie pentru a calcula pretul final al unei comezni in tabela orders
CREATE FUNCTION calculate_final_price_per_order(orderID INT)
RETURNS DECIMAL(10,2)
DETERMINISTIC
BEGIN
	DECLARE finalPrice DECIMAL (10, 2);
    
    SELECT SUM(total_price) INTO finalPrice
    FROM order_items
    WHERE id_order = orderID;
    
    RETURN finalPrice;
END;
//

DELIMITER ;