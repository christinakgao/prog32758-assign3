INSERT INTO Book(title, authors) VALUES
	('The Six Wives of Henry VIII', 'Alison Weir'),
	('Frieren: Beyond Journeys End', 'Mei Hachimoku'),
	('Wool', 'Hugh Howey'),
	('Enders Game', 'Orson Scott Card'),
	('The Ones Who Walk Away from Omelas', 'Ursula K. Le Guin'),
	('Made in Abyss', 'Akihito Tsukushi'),
	('The Hunger Games', 'Suzanne Collins'),
	('The Bad Beginning', 'Lemony Snicket (Daniel Handler)'),
	('The Handmaids Tale', 'Margaret Atwood'),
	('Lord of the Flies', 'William Golding'),
	('How to Kill a Monster', 'R. L. Stein');
	
	
INSERT INTO Review(book_id, review) VALUES
	(1, 'Riveting!'),
	(2, 'This book changed my life...'),
	(3, 'Got hooked on the TV show and decided to read the books too.'),
	(2, 'What a fantastic journey!'),
	(11, 'Super nostalgic... I was so scared of the monster when I was younger.');
	
INSERT INTO Users
(username, password, enabled, role, account_non_expired, account_non_locked, credentials_non_expired ) values ( 'yourBestMaker', '$2a$10$JiFraf9tb8dskd0xZQOCm.tgRraVp60haCAXvi0tIYNhuV0TWmYh6', TRUE,'ROLE_USER',TRUE, TRUE, TRUE); --hash password is password123--
INSERT INTO Users
(username, password, enabled, role, account_non_expired, account_non_locked, credentials_non_expired ) values ( 'theMan', '$2a$10$iT4Qipfrm7aDZ2EKEdW1F.jbwnyfZ397im5FTcuASLCPmotUoSEe.', TRUE,'ROLE_ADMIN',TRUE, TRUE, TRUE);-- hash password is coolbeans--
