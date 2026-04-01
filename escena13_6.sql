create database escena13_6;
use escena13_6;
CREATE TABLE Aula (
    id_Aula INT PRIMARY KEY,
    nombre VaRCHAR(30)
);
GRANT RELOAD ON *.* TO 'Control_escolar'@'localhost';

 create table grupo(
    id_grupo char(50) primary key,
    nivel_grupo char(50)
    );
    
CREATE TABLE Docente (
    id_Docente INT PRIMARY KEY,
    nombre VARCHAR(100),
    fecha_de_nacimiento DATE,
    edad INT
);

CREATE TABLE Disciplina (
    id_Disciplina INT PRIMARY KEY,
    nombre VARCHAR(50),
    nivel VARCHAR(30),
    id_Docente INT,
    id_grupo char(50),
    FOREIGN KEY (id_Docente) REFERENCES Docente(id_Docente) ON DELETE CASCADE,
    FOREIGN KEY (id_grupo) REFERENCES grupo(id_grupo) ON DELETE CASCADE
);
CREATE TABLE Alumno (
    id_Alumno INT PRIMARY KEY, 
    nombre VARCHAR(100),
    id_Disciplina int,
    edad INT,
    fecha_de_nacimiento DATE,
    numero_de_emergencia INT,
    nombre_tutor char(50),
    id_grupo char(50),
	FOREIGN KEY (id_Disciplina) REFERENCES Disciplina(id_Disciplina) ON DELETE CASCADE,
    FOREIGN KEY (id_grupo) REFERENCES Disciplina(id_grupo) ON DELETE CASCADE
);

CREATE TABLE horarios_clases(
    id_Horario INT PRIMARY KEY,
    dia_semana VARCHAR(20),
    hora_inicio DATE,
    hora_fin DATE,
    id_Aula INT,
    id_Disciplina INT,
    FOREIGN KEY (id_Aula) REFERENCES Aula(id_Aula) ON DELETE CASCADE,
    FOREIGN KEY (id_Disciplina) REFERENCES Disciplina(id_Disciplina) ON DELETE CASCADE
    );    
    
create table usuario(id int auto_increment primary key, 
				nombre varchar (50), apellido varchar(50), 
				email varchar(50), contraseña varchar(50), tipo_usuario varchar (10));
                
select * from usuario;


CREATE USER 'Control_escolar'@'localhost'IDENTIFIED BY '123';
GRANT CREATE USER, DROP, GRANT OPTION, SELECT, INSERT, UPDATE, DELETE, 
      CREATE, DROP, ALTER, 
      CREATE VIEW, SHOW VIEW, TRIGGER, 
      EVENT, EXECUTE ON *.* TO 'Control_escolar'@'localhost';
       
GRANT TRIGGER, CREATE ROUTINE, ALTER ROUTINE, EXECUTE
ON *.* TO 'Control_escolar'@'localhost'; 

grant super on *.* to 'Control_escolar'@'localhost'; 
      
     GRANT REFERENCES ON escena13_6.* TO 'Control_escolar'@'localhost';
FLUSH PRIVILEGES;

      
select * from alumno;
use escena13_6;
ALTER TABLE horario
ADD CONSTRAINT horario_ibfk_1
FOREIGN KEY (id_Aula) REFERENCES aula(id_Aula);

show tables;
show create table disciplina;



ALTER TABLE horarios_clases DROP FOREIGN KEY horarios_clases_ibfk_2;
ALTER TABLE disciplina MODIFY COLUMN id_Disciplina INT NOT NULL AUTO_INCREMENT;


ALTER TABLE horarios_clases DROP FOREIGN KEY horarios_clases_ibfk_2;
ALTER TABLE alumno DROP FOREIGN KEY alumno_ibfk_1;


ALTER TABLE disciplina MODIFY COLUMN id_Disciplina INT NOT NULL AUTO_INCREMENT;

ALTER TABLE disciplina MODIFY COLUMN id_Disciplina INT NOT NULL AUTO_INCREMENT;






ALTER TABLE horarios_clases DROP FOREIGN KEY horarios_clases_ibfk_2;
ALTER TABLE alumno DROP FOREIGN KEY alumno_ibfk_1;
ALTER TABLE horario DROP FOREIGN KEY horario_ibfk_2;





ALTER TABLE horarios_clases
ADD CONSTRAINT horarios_clases_ibfk_2 FOREIGN KEY (id_Disciplina)
REFERENCES disciplina(id_Disciplina);

ALTER TABLE alumno
ADD CONSTRAINT alumno_ibfk_1 FOREIGN KEY (id_Disciplina)
REFERENCES disciplina(id_Disciplina);

ALTER TABLE horario
ADD CONSTRAINT horario_ibfk_2 FOREIGN KEY (id_Disciplina)
REFERENCES disciplina(id_Disciplina);





SHOW PROCEDURE STATUS WHERE Db = 'escena13_6';





GRANT REFERENCES ON escena13_6.* TO 'Control_escolar'@'localhost';
FLUSH PRIVILEGES;




DELIMITER //

CREATE PROCEDURE generar_horarios()
BEGIN
    DECLARE done INT DEFAULT FALSE;
    DECLARE v_id INT;
    DECLARE v_dia VARCHAR(15);
    DECLARE v_hora TIME;
    DECLARE v_docente INT;
    DECLARE v_aula INT;
    DECLARE v_disciplina INT;

    DECLARE cur CURSOR FOR 
        SELECT id_Disciplina, id_Docente FROM disciplina;

    DECLARE CONTINUE HANDLER FOR NOT FOUND SET done = TRUE;

    DELETE FROM horario; -- limpia horarios anteriores

    OPEN cur;

    horarios_loop: LOOP
        FETCH cur INTO v_disciplina, v_docente;
        IF done THEN
            LEAVE horarios_loop;
        END IF;

        -- Seleccionar una aula disponible aleatoriamente
        SELECT id_Aula INTO v_aula FROM aula ORDER BY RAND() LIMIT 1;

        -- Generar un día y hora aleatoria
        SET v_dia = ELT(FLOOR(1 + RAND() * 6), 'Lunes', 'Martes', 'Miércoles', 'Jueves', 'Viernes', 'Sabado');
        SET v_hora = MAKETIME(FLOOR(8 + (RAND() * 6)), 0, 0);

        -- Validar disponibilidad (no repetir aula ni docente)
        WHILE EXISTS (
            SELECT 1 FROM horario 
            WHERE dia_semana = v_dia 
              AND (id_Aula = v_aula OR id_Docente = v_docente)
              AND hora_inicio = v_hora
        ) DO
            SET v_dia = ELT(FLOOR(1 + RAND() * 6), 'Lunes', 'Martes', 'Miércoles', 'Jueves', 'Viernes', 'Sabado');
            SET v_hora = MAKETIME(FLOOR(8 + (RAND() * 6)), 0, 0);
        END WHILE;

        -- Insertar horario
        INSERT INTO horario(dia_semana, hora_inicio, hora_fin, id_Aula, id_Disciplina, id_Docente)
        VALUES (
            v_dia,
            v_hora,
            ADDTIME(v_hora, '01:00:00'),
            v_aula,
            v_disciplina,
            v_docente
        );

    END LOOP;

    CLOSE cur;
END //

DELIMITER ;

select *from alumno;

DELIMITER //
CREATE PROCEDURE actualizar_nivel_alumno(IN p_id INT, IN p_id_grupo CHAR(50))
BEGIN
    UPDATE alumno SET id_grupo = p_id_grupo WHERE id_Alumno = p_id;
END //
DELIMITER ;

DELIMITER //
CREATE PROCEDURE actualizar_disciplina_alumno(IN p_id INT, IN p_id_disciplina INT)
BEGIN
    UPDATE alumno SET id_Disciplina = p_id_disciplina WHERE id_Alumno = p_id;
END //
DELIMITER ;

select *from disciplina;
DESCRIBE horario;
ALTER TABLE horario ADD COLUMN id_Docente INT;
ALTER TABLE horario
ADD CONSTRAINT fk_docente_horario FOREIGN KEY (id_Docente) REFERENCES docente(id_Docente);

CALL generar_horarios();


show create table grupo;




SELECT 
    a.id_Alumno, 
    a.nombre, 
    a.correo, 
    g.nivel_grupo, 
    d.nombre AS disciplina
FROM 
    alumno a
LEFT JOIN 
    grupo g ON a.id_grupo = g.id_grupo
LEFT JOIN 
    disciplina d ON a.id_Disciplina = d.id_Disciplina
ORDER BY 
    d.nombre, g.nivel_grupo, a.nombre;
    
    
    
    
    
    SELECT id_Alumno, id_grupo, id_Disciplina FROM alumno;
    SELECT * FROM alumno WHERE id_grupo = 'G1';
    SELECT DISTINCT id_grupo FROM alumno;

use escena13_6;
DELETE FROM horario WHERE id_Horario = 27;

SELECT * FROM horario;
select *from docente;




SELECT * FROM docente WHERE id_Docente = 30;


SELECT * FROM alumno WHERE correo = 'Alumno128' AND contrasena = '2025-128';

SELECT User, Host FROM mysql.user;   
SELECT * FROM alumno WHERE id_Alumno = 128;
