CREATE TABLE IF NOT EXISTS QUESTION (
    ID INT AUTO_INCREMENT PRIMARY KEY,
    DESCRIPTION VARCHAR(250) NOT NULL
);

INSERT INTO QUESTION (ID, DESCRIPTION) VALUES (1, 'Cual es la diferencia entre JRE y JDK?');
INSERT INTO QUESTION (ID, DESCRIPTION) VALUES (2, 'Cual es la diferencia entre las classes String, StringBuilder y StringBuffer?');
INSERT INTO QUESTION (ID, DESCRIPTION) VALUES (3, 'Cuantos objetos se crean en la siguiente sentecia de código Java: String a = new String("Pablo"); String b = new String("Pablo");');
