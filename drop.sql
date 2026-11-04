
    set client_min_messages = WARNING;

    alter table if exists biciclette 
       drop constraint if exists FKf3dfw25tgwwdatmntvbfgkdlp;

    alter table if exists biciclette 
       drop constraint if exists fk_sospenzione;

    alter table if exists macchina 
       drop constraint if exists FKhhk1fxykgkaig9wvkdycjncu2;

    alter table if exists moto 
       drop constraint if exists FK893boxjxrhxuyuqr3is7jb9lc;

    alter table if exists veicoli 
       drop constraint if exists fk_categoria;

    alter table if exists veicoli 
       drop constraint if exists fk_colore;

    alter table if exists veicoli 
       drop constraint if exists fk_marca;

    alter table if exists veicoli 
       drop constraint if exists fk_tipo_alimentazione;

    alter table if exists veicoli 
       drop constraint if exists fk_tipo_veicolo;

    drop table if exists biciclette cascade;

    drop table if exists categorie_veicolo cascade;

    drop table if exists colore cascade;

    drop table if exists macchina cascade;

    drop table if exists marca cascade;

    drop table if exists messaggi_sistema cascade;

    drop table if exists moto cascade;

    drop table if exists tipo_alimentazione cascade;

    drop table if exists tipo_sospenzione cascade;

    drop table if exists tipo_veicolo cascade;

    drop table if exists veicoli cascade;
