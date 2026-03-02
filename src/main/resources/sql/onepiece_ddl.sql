drop database if exists onepiece;
create database onepiece;
use onepiece;

create table frutaDiablo(
	id bigint primary key auto_increment,
    nombre varchar(250),
    tipo varchar(250),
    color varchar(250),
    descripcion text
);

create table personaje(
	id bigint primary key auto_increment,
    nombre varchar(250),
    edad int,
    faccion varchar(250),
    recompensa bigint,
    id_fruta bigint unique,
	constraint fk_personaje_frutaDiablo foreign key (id_fruta) REFERENCES frutaDiablo (id)
);

-- INSERTS
insert into frutaDiablo (nombre, tipo, color, descripcion) values
('Gomu Gomu no Mi', 'Paramecia', 'Violeta', 'Cuerpo de propiedades elásticas'),
('Mera Mera no Mi', 'Logia', 'Naranja', 'Transformación y control del fuego'),
('Hito Hito no Mi: Nika', 'Zoan Mitológica', 'Blanco', 'Poderes del Dios del Sol'),
('Ope Ope no Mi', 'Paramecia', 'Rojo', 'Creación de salas de operaciones (ROOM)'),
('Hana Hana no Mi', 'Paramecia', 'Rosa', 'Hace florecer partes del cuerpo en superficies'),
('Yami Yami no Mi', 'Logia', 'Negro', 'Control de la gravedad y oscuridad'),
('Uo Uo no Mi: Seiryu', 'Zoan Mitológica', 'Azul', 'Transformación en dragón azur'),
('Mochi Mochi no Mi', 'Paramecia Especial', 'Blanco', 'Generación y control de mochi'),
('Suna Suna no Mi', 'Logia', 'Arena', 'Transformación y control de la arena'),
('Goro Goro no Mi', 'Logia', 'Dorado', 'Control absoluto de la electricidad');

insert into personaje (nombre, edad, faccion, recompensa, id_fruta) values
('Monkey D. Luffy', 19, 'Piratas de Sombrero de Paja', 3000000000, 3),
('Roronoa Zoro', 21, 'Piratas de Sombrero de Paja', 1100100000, NULL),
('Portgas D. Ace', 20, 'Piratas de Barbablanca', 550000000, 2),
('Trafalgar Law', 26, 'Piratas de Heart', 3000000000, 4),
('Nico Robin', 30, 'Piratas de Sombrero de Paja', 930000000, 5),
('Marshall D. Teach', 40, 'Piratas de Barbanegra', 3996000000, 6),
('Kaido', 59, 'Piratas de las Bestias', 4611100000, 7),
('Sir Crocodile', 46, 'Cross Guild', 1965000000, 9),
('Charlotte Katakuri', 48, 'Piratas de Big Mom', 1057000000, 8),
('Vinsmoke Sanji', 21, 'Piratas de Sombrero de Paja', 1032000000, NULL);
