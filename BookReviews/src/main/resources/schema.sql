CREATE TABLE IF NOT EXISTS Book (
	id			INT PRIMARY KEY AUTO_INCREMENT,
	title		VARCHAR(50) NOT NULL,
	authors		VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS Review (
	id			INT PRIMARY KEY AUTO_INCREMENT,
	bookId		INT NOT NULL,
	rating		INT NOT NULL,
	review		VARCHAR(500),
	CONSTRAINT Review FOREIGN KEY (bookId) REFERENCES Book(id)
);

CREATE TABLE IF NOT EXISTS Users (
	id			INT PRIMARY KEY AUTO_INCREMENT,
	username	VARCHAR(50) NOT NULL UNIQUE,
	password	VARCHAR(50) NOT NULL,
	enabled		BOOLEAN NOT NULL DEFAULT TRUE,
	role		VARCHAR(50) NOT NULL DEFAULT 'ROLE_USER'
);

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