-- =====================================
-- CREACIÓN BASE DE DATOS
-- =====================================

CREATE DATABASE liga_pokemon;

USE liga_pokemon;

-- =====================================
-- TABLA USUARIO
-- =====================================

CREATE TABLE Usuario(

	idUsuario INT AUTO_INCREMENT PRIMARY KEY,
	nombre VARCHAR(50) NOT NULL UNIQUE,
	contrasena VARCHAR(50) NOT NULL

);

-- =====================================
-- TABLA PREGUNTA SEGURIDAD
-- =====================================

CREATE TABLE PreguntaSeguridad(

	idPregunta INT AUTO_INCREMENT PRIMARY KEY,
	pregunta VARCHAR(100) NOT NULL

);

-- =====================================
-- TABLA RESPUESTA SEGURIDAD
-- =====================================

CREATE TABLE RespuestaSeguridad(

	idUsuario INT,
	idPregunta INT,
	respuesta VARCHAR(100) NOT NULL,

	PRIMARY KEY(idUsuario,idPregunta),

	FOREIGN KEY(idUsuario)
	REFERENCES Usuario(idUsuario)
	ON DELETE CASCADE
	ON UPDATE CASCADE,

	FOREIGN KEY(idPregunta)
	REFERENCES PreguntaSeguridad(idPregunta)
	ON DELETE CASCADE
	ON UPDATE CASCADE

);

-- =====================================
-- TABLA ENTRENADOR
-- =====================================

CREATE TABLE Entrenador(

	idEntrenador INT AUTO_INCREMENT PRIMARY KEY,
	nombre VARCHAR(50) NOT NULL UNIQUE,
	nivel INT NOT NULL

);

-- =====================================
-- DATOS DE PRUEBA
-- =====================================

INSERT INTO Usuario(nombre,contrasena) VALUES
('admin','1234'),
('oak','pokemon');

INSERT INTO PreguntaSeguridad(pregunta) VALUES
('¿Color favorito?'),
('¿Nombre de tu mascota?'),
('¿Ciudad de nacimiento?');

INSERT INTO RespuestaSeguridad VALUES
(1,1,'rojo'),
(1,2,'pikachu'),
(2,1,'verde'),
(2,3,'pueblo paleta');

INSERT INTO Entrenador(nombre,nivel) VALUES
('Ash',10),
('Misty',8),
('Brock',9);