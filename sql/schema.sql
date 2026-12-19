DROP DATABASE IF EXISTS contractes_palma;
CREATE DATABASE contractes_palma 
	CHARACTER SET utf8mb4
	COLLATE utf8mb4_unicode_ci;
USE contractes_palma;



create table empreses (
emp_id INT auto_increment not null,
emp_nom_original VARCHAR(255) not null,
emp_nom_normalitzat VARCHAR(255) not null,
constraint emp_PK primary key (emp_id),
constraint emp_UK unique key (emp_nom_normalitzat)
);

create table contractes (
con_id INT auto_increment not null,
con_data DATE not null,
con_import_eur DECIMAL (10,2) not null,
con_objecte TEXT not null,
con_trimestre_origen VARCHAR (10) not null,
con_emp_id INT not null,
constraint con_PK primary key (con_id),
constraint con_FK foreign key (con_emp_id) references empreses (emp_id)
);