INSERT INTO property_type(name) VALUES ('Квартира'), ('Дом'), ('Офис');

INSERT INTO agent(full_name, phone) VALUES
  ('Айбек Токтогулов', '+996700111222'),
  ('Нургуль Исакова', '+996555333444');

INSERT INTO customer(name, email) VALUES ('Демо Клиент', 'client@demo.kg');

INSERT INTO property(title, address, city, price, area, rooms, status, type_id, agent_id) VALUES
  ('2-комнатная квартира в центре', 'ул. Чуй 100', 'Бишкек', 85000, 62.5, 2, 'AVAILABLE', 1, 1),
  ('Просторный дом с участком', 'ул. Садовая 5', 'Бишкек', 180000, 140, 5, 'AVAILABLE', 2, 2),
  ('Офис в бизнес-центре', 'пр. Манаса 20', 'Бишкек', 60000, 40, 2, 'AVAILABLE', 3, 1),
  ('1-комнатная квартира у парка', 'ул. Ибраимова 12', 'Бишкек', 52000, 38, 1, 'AVAILABLE', 1, 2),
  ('Дом у озера', 'ул. Озёрная 3', 'Чолпон-Ата', 150000, 110, 4, 'AVAILABLE', 2, 1),
  ('3-комнатная квартира', 'ул. Ленина 45', 'Ош', 70000, 85, 3, 'AVAILABLE', 1, 2);

INSERT INTO viewing_request(customer_id, property_id, preferred_date, status) VALUES
  (1, 1, DATE '2027-01-15', 'PENDING');
