insert into artista(nome,data_fundacao,pais_origem,ativo) values('Amado Batista','1971-01-01','Brasil',true);

insert into artista(nome,data_fundacao,pais_origem, ativo) values('Tim Maia','1967-07-03','Brasil',false);

insert into artista(nome,data_fundacao,pais_origem, ativo) values('Michael Jackson','1982-09-04','EUA',false);

insert into artista(nome,data_fundacao,pais_origem, ativo) values('Cranberries','1978-10-04','Suécia',false);

insert into artista(nome,data_fundacao, pais_origem, ativo) values('Foo Fighters','1995-11-05','EUA',true);

insert into integrante(fk_artista, nome,data_nascimento,funcao) values(1, 'Amado Batista', '1952-01-01','VOCALISTA');

insert into integrante(fk_artista, nome,data_nascimento,funcao) values(2, 'Tim Maia', '1942-02-01','VOCALISTA');

insert into integrante(fk_artista, nome,data_nascimento,funcao) values(3, 'Louis Jonhson', '1950-09-02','BAIXISTA');

insert into integrante(fk_artista, nome, data_nascimento,funcao) values(4, 'Fergal Lawler', '1976-07-08','BATERISTA');

insert into integrante(fk_artista, nome,data_nascimento,funcao) values(5, 'Dave Grohl', '1969-05-04','GUITARRISTA');

insert into musica(fk_artista,titulo,data_lancamento,duracao,genero) values(1,'Seresteiro da Noite','2004-09-02',5.13,'MPB');

insert into musica(fk_artista,titulo,data_lancamento,duracao,genero) values(2,'Descobridor dos 7 Mares','1977-05-02',4.27,'MPB');

insert into musica(fk_artista,titulo,data_lancamento,duracao,genero) values(3,'Smooth Criminal','1987-09-04',5.31,'POP');

insert into musica(fk_artista,titulo,data_lancamento,duracao,genero) values(4,'Linger','1993-04-01',3.49,'ROCK');

insert into musica(fk_artista,titulo,data_lancamento,duracao,genero) values(5,'Everlong','1997-05-09',4.11,'ROCK');


