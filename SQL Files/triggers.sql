DELIMITER //

-- Un trigger pentru actualizarea stocului in urma unei comenzi
CREATE TRIGGER update_stock_trigger 
AFTER INSERT ON order_items
FOR EACH ROW
BEGIN
	UPDATE comics
    SET stock = stock - NEW.quantity
    WHERE id_comic = NEW.id_comic;

END //

-- Un trigger pentru calcularea inainte de inserare a pretului total per produs comandat
CREATE TRIGGER set_total_price_before_insert
BEFORE INSERT ON order_items
FOR EACH ROW
BEGIN
  SET NEW.total_price = calculate_total_price_per_product(NEW.id_comic, NEW.quantity);
  
END //

-- Un trigger pentru actualizarea rating-ului unei francize atunci cand este introdus ca produs un nou comic
CREATE TRIGGER update_franchise_average_rating
AFTER INSERT ON comics
FOR EACH ROW
BEGIN
	DECLARE avg_rating DECIMAL(10,2);
    
    -- Recalculam media aritmetica a tuturor rating-urilor pentru comic-urile cu franciza corespunzatoare comic-ului nou adaugat
    SELECT AVG(rating)
    INTO avg_rating
    FROM comics
    WHERE id_franchises = NEW.id_franchises;
    
    -- Actualizam rating-ul
    UPDATE franchises
    SET average_rating = avg_rating
    WHERE id_franchises = NEW.id_franchises;
    
END //

DELIMITER ;


