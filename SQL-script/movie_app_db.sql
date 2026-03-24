DROP SCHEMA IF EXISTS movie_app_db;
CREATE SCHEMA movie_app_db;
USE movie_app_db;

SET FOREIGN_KEY_CHECKS = 0;

CREATE TABLE users (
  id int NOT NULL AUTO_INCREMENT,
  username varchar(50) NOT NULL,
  display_name varchar(100),
  email varchar(50),
  password varchar(255) NOT NULL,
  role varchar(20) DEFAULT 'ROLE_USER',

  PRIMARY KEY (id),
  UNIQUE KEY USERNAME_UNIQUE (username)
);


CREATE TABLE movies (
  id int NOT NULL AUTO_INCREMENT,
  title VARCHAR(255) NOT NULL,
  year VARCHAR(255),
  imdb_id VARCHAR(255) NOT NULL,
  actors VARCHAR(255),
  plot VARCHAR(255),
  imdb_rating VARCHAR(255),
  poster VARCHAR(255),
  type VARCHAR(255),
  
  PRIMARY KEY (id),
  UNIQUE KEY imdb_id_UNIQUE (imdb_id) 
);


CREATE TABLE movie_rating (
  id int NOT NULL AUTO_INCREMENT,
  rating int not NULL check (rating BETWEEN 1 AND 5),
  user_id int not NULL,
  movie_id int not NULL,
  
  PRIMARY KEY (id),
  KEY FK_USER_idx (user_id),
  KEY FK_MOVIE_idx (movie_id),
  
  UNIQUE KEY unique_user_movie (user_id, movie_id),
  
  CONSTRAINT FK_USER FOREIGN KEY (user_id) 
	REFERENCES users (id) ON DELETE cascade,
  
  CONSTRAINT FK_MOVIE FOREIGN KEY (movie_id) 
	REFERENCES movies (id) ON DELETE cascade
);

CREATE TABLE favorites (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    movie_id INT NOT NULL,

    CONSTRAINT fk_favorites_user FOREIGN KEY (user_id)
        REFERENCES users(id) ON DELETE CASCADE,
        
	CONSTRAINT fk_favorites_movie FOREIGN KEY (movie_id)
        REFERENCES movies(id) ON DELETE CASCADE,

    UNIQUE KEY unique_user_fav (user_id, movie_id)
);

SET FOREIGN_KEY_CHECKS = 1;