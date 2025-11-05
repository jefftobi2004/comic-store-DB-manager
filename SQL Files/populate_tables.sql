INSERT INTO author ( author_name, date_birth, phone_number, address, salary, age)
VALUES
  ('Stan Lee', '1922-12-28', '1234567890', 'New York', 50000.00, 99),
  ('Alan Moore', '1953-11-18', '0987654321', 'London', 45000.00, 68),
  ('Akira Toriyama', '1955-04-05', '9876543210', 'Nagoya', 60000.00, 68),
  ('Geoff Johns', '1973-01-25', '4567890123', 'Michigan', 55000.00, 50),
  ('Brian Michael Bendis', '1967-08-18', '3210987654', 'Cleveland', 48000.00, 56),
  ('Neil Gaiman', '1960-11-10', '8901234567', 'England', 52000.00, 63),
  ('Mashima Hiro', '1977-05-27', '6543210987', 'Tokyo', 58000.00, 46),
  ('Grant Morrison', '1960-01-31', '2345678901', 'Scotland', 53000.00, 63),
  ('Gail Simone', '1974-07-29', '9012345678', 'Oregon', 47000.00, 49),
  ('Kohei Horikoshi', '1986-11-20', '7654321098', 'Tokyo', 59000.00, 36);
  
INSERT INTO franchises (franchises_name, headquarters, budget, date_foundation, id_author)
VALUES
  ('Marvel Cinematic Universe', 'Los Angeles', 50000000.00, '2008-05-02', 1),
  ('DC Extended Universe', 'Burbank', 45000000.00, '2013-06-14', 2),
  ('Dragon Ball franchises', 'Tokyo', 6000000.00, '1984-11-20', 3),
  ('The Walking Dead Universe', 'Atlanta', 55000000.00, '2010-10-31', 4),
  ('X-Men Series', 'Los Angeles', 48000000.00, '2000-07-14', 5),
  ('Harry Potter franchises', 'London', 52000000.00, '2001-11-16', 6),
  ('One Piece franchises', 'Tokyo', 5800000.00, '1997-07-22', 7),
  ('Batman Series', 'Burbank', 53000000.00, '1989-06-23', 8),
  ('Wonder Woman franchises', 'Burbank', 47000000.00, '2017-06-02', 9),
  ('My Hero Academia franchises', 'Tokyo', 5900000.00, '2014-07-07', 10);
  
INSERT INTO comics (id_author, id_franchises, comic_name, rating, price, stock, points, short_description)
VALUES
  (1, 1, 'Iron Man #1', 4.5, 9.99, 50, 80, 'The first issue of Iron Man series.'),
  (2, 2, 'Batman: The Dark Knight Returns', 4.8, 12.99, 30, 120, 'A classic Batman graphic novel.'),
  (3, 3, 'Dragon Ball Z Vol. 1', 4.7, 8.99, 70, 75, 'The first volume of Dragon Ball Z manga.'),
  (4, 2, 'Wonder Woman #1', 4.6, 9.99, 40, 85, 'The debut issue of Wonder Woman series.'),
  (5, 1, 'X-Men #1', 4.4, 11.99, 60, 105, 'The first issue of X-Men series.'),
  (6, 4, 'The Walking Dead #1', 4.9, 10.99, 20, 95, 'The first issue of The Walking Dead comic series.'),
  (7, 3, 'One Piece Vol. 1', 4.7, 7.99, 80, 65, 'The first volume of One Piece manga.'),
  (8, 2, 'Batman: Year One', 4.8, 11.99, 35, 105, 'A renowned Batman storyline.'),
  (9, 2, 'Superman: Red Son', 4.7, 10.99, 25, 95, 'An alternative take on Superman.'),
  (10, 4, 'The Walking Dead Compendium 1', 4.9, 29.99, 15, 250, 'The first compendium of The Walking Dead series.'),
  (2, 1, 'Spider-Man: The Clone Saga', 4.3, 9.99, 45, 85, 'A popular Spider-Man storyline.'),
  (3, 3, 'Naruto Vol. 1', 4.6, 7.99, 75, 60, 'The first volume of Naruto manga.'),
  (4, 2, 'Justice League #1', 4.5, 9.99, 55, 85, 'The first issue of Justice League series.'),
  (5, 1, 'Avengers #1', 4.4, 11.99, 65, 105, 'The first issue of Avengers series.'),
  (6, 4, 'Saga #1', 4.8, 12.99, 18, 115, 'The first issue of Saga comic series.'),
  (7, 3, 'Attack on Titan Vol. 1', 4.7, 8.99, 90, 75, 'The first volume of Attack on Titan manga.'),
  (8, 2, 'Superman: Birthright', 4.6, 10.99, 30, 95, 'A retelling of Superman\'s origin story.'),
  (9, 2, 'Batman: Hush', 4.9, 12.99, 28, 120, 'A popular Batman storyline.'),
  (10, 4, 'The Walking Dead #100', 4.7, 9.99, 22, 85, 'A milestone issue in The Walking Dead series.'),
  (1, 1, 'Thor #1', 4.5, 9.99, 40, 85, 'The first issue of Thor series.'),
  (2, 2, 'The Killing Joke', 4.8, 12.99, 33, 115, 'A iconic Batman graphic novel.'),
  (3, 3, 'Bleach Vol. 1', 4.6, 8.99, 60, 70, 'The first volume of Bleach manga.'),
  (4, 2, 'Aquaman #1', 4.4, 9.99, 50, 85, 'The first issue of Aquaman series.'),
  (5, 1, 'Wolverine #1', 4.3, 11.99, 70, 100, 'The first issue of Wolverine series.'),
  (6, 4, 'Invincible #1', 4.9, 10.99, 25, 95, 'The first issue of Invincible comic series.'),
  (7, 3, 'Death Note Vol. 1', 4.7, 7.99, 85, 60, 'The first volume of Death Note manga.'),
  (8, 2, 'Green Lantern: Rebirth', 4.8, 11.99, 38, 105, 'A significant Green Lantern storyline.'),
  (1, 5, 'Captain America #1', 4.6, 9.99, 50, 85, 'The first issue of Captain America series.'),
  (2, 6, 'The Lord of the Rings: The Fellowship of the Ring', 4.9, 14.99, 30, 140, 'A comic adaptation of the fantasy novel.'),
  (3, 7, 'Fullmetal Alchemist Vol. 1', 4.8, 7.99, 70, 60, 'The first volume of Fullmetal Alchemist manga.'),
  (4, 8, 'Batgirl #1', 4.5, 9.99, 40, 85, 'The first issue of Batgirl series.'),
  (5, 9, 'Deadpool #1', 4.4, 11.99, 60, 105, 'The first issue of Deadpool series.'),
  (6, 10, 'Attack on Titan: Season 1', 4.7, 16.99, 20, 160, 'A comic adaptation of Attack on Titan anime season 1.'),
  (7, 5, 'Spider-Man: Maximum Carnage', 4.8, 12.99, 35, 115, 'A classic Spider-Man storyline.'),
  (8, 6, 'The Hobbit', 4.7, 13.99, 25, 125, 'A comic adaptation of the fantasy novel.'),
  (9, 7, 'One Punch Man Vol. 1', 4.6, 8.99, 80, 70, 'The first volume of One Punch Man manga.'),
  (10, 8, 'Catwoman #1', 4.9, 9.99, 15, 85, 'The first issue of Catwoman series.'),
  (9, 2, 'The Dark Knight Strikes Again', 4.7, 10.99, 27, 95, 'A sequel to The Dark Knight Returns.');
  
INSERT INTO clients (name, age, email, phone_number, address, password)
VALUES
  ('Sarah Thompson', 30, 'sarah.thompson@google.com', '5551234567', '321 Maple Rd', 'cyver243'),
  ('David Wilson', 45, 'david.wilson@google.com', '5552345678', '789 Pine Ln', 'zyve45'),
  ('Emily Davis', 33, 'emily.davis@google.com', '5553456789', '987 Cedar Ave', 'wetir23'),
  ('Michael Anderson', 55, 'michael.anderson@google.com', '5554567890', '654 Birch St', 'abcty567'),
  ('Sophia Martinez', 27, 'sophia.martinez@google.com', '5555678901', '123 Walnut Dr', 'hgsn54'),
  ('Daniel Taylor', 39, 'daniel.taylor@yahoo.com', '5556789012', '456 Oakwood Ave', 'ytnz45'),
  ('Olivia Harris', 31, 'olivia.harris@yahoo.com', '5557890123', '890 Cherry Rd', 'plodc33'),
  ('Jacob Clark', 48, 'jacob.clark@yahoo.com', '5558901234', '789 Willow Ln', 'jplkl77'),
  ('Ava Allen', 25, 'ava.allen@yahoo.com', '5559012345', '456 Elmwood Dr', 'lkjh67'),
  ('Ethan Baker', 36, 'ethan.baker@google.com', '5550123456', '321 Oak Ln', 'ytu76'),
  ('Mia Turner', 29, 'mia.turner@google.com', '5553456789', '987 Elm St', 'plmko12'),
  ('James Carter', 42, 'james.carter@yahoo.com', '5556789012', '654 Pine Rd', 'qazws23');
  
INSERT INTO order_statuses VALUES (1,'Processed');
INSERT INTO order_statuses VALUES (2,'Shipped');
INSERT INTO order_statuses VALUES (3,'Delivered');

INSERT INTO orders (id_client, shipping_address, payment_method, shipping_method)
VALUES
	(1, '321 Maple Rd', 'Credit Card', 'Standard'),
    (4, '654 Birch St', 'Cash', 'Express'),
    (2, '789 Pine Ln', 'PayPal', 'Express'),
    (3, '987 Cedar Ave', 'Debit Card', 'Standard');
    
INSERT INTO order_items (id_order, id_comic, quantity)
VALUES
	(1, 1, 2),       
	(1, 3, 1),        
	(1, 6, 1),       
	(1, 28, 1),
    (2, 5, 1),       
	(2, 10, 1),      
	(2, 25, 2),
    (3, 7, 1),        
	(3, 35, 1),
    (4, 20, 1);