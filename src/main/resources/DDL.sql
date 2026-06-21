drop table if exists super_powers, epic_fight, headquarters, hero, fighters, have_powers, team;

create table if not exists super_powers (
    id            INT generated always as identity primary key,
    name_power    varchar(30) not null,

    constraint super_powers_name_power_length check (length(name_power) <= 30),
    constraint super_powers_name_power_unique unique(name_power)
);

create table if not exists epic_fight (
    id              INT generated always as identity primary key,
    name            varchar(30) not null,
    date_fight      date not null,
    place           varchar(50) not null,
    result_fight    varchar(30) not null,

    constraint epic_fight_date_not_future check (date_fight <= current_date),

    constraint epic_fight_name_length check (length(name) <= 30),
    constraint epic_fight_place_length check (length(place) <= 30),
    constraint epic_fight_result_length check (length(result_fight) <= 30),

    -- допустимые исходы битвы
    constraint epic_fight_result_values check (result_fight in (
        'Победа светлой стороны',
        'Победа сил зла',
        'Ничья'
    )),

    constraint epic_fight_name_unique unique(name)
);

create table if not exists headquarters (
    id                INT generated always as identity primary key,
    type_hq           varchar(15) not null,
    adress            varchar(60) not null,
    security_level    varchar(15) not null,


    constraint headquarters_type_hq_length check (length(type_hq) <= 15),
    constraint headquarters_adress_length check (length(adress) <= 60),
    constraint headquarters_adress_unique unique(adress),
    constraint headquarters_security_level_length check (length(security_level) <= 15),

    constraint headquarters_type_hq_values check (type_hq in ('Герой', 'Злодей')),

    constraint headquarters_security_level_values check (security_level in (
        'Низкий', 'Средний', 'Высокий'
    ))
);

create table if not exists hero (
    id                INT generated always as identity primary key,
    enemy_id          INT,
    headquarter_id    INT,
    name              varchar(20) not null,
    real_person       varchar(50) not null,
    role_hero         varchar(15) not null,

    constraint hero_name_length check (length(name) <= 20),
    constraint hero_real_person_length check (length(real_person) <= 50),
    constraint hero_role_hero_length check (length(role_hero) <= 15),

    constraint hero_role_hero_values check (role_hero in ('Герой', 'Злодей')),

    constraint hero_enemy_foreign_key foreign key (enemy_id)
        references hero(id) on delete set null,
    constraint hero_headquarter_foreign_key foreign key (headquarter_id)
        references headquarters(id) on delete restrict,

    constraint hero_name_unique unique(name)
);

create table if not exists fighters (
    id           INT generated always as identity primary key,
    hero_id      INT not null,
    fight_id     INT not null,

    constraint fighters_hero_id_foreign_key foreign key (hero_id)
        references hero(id) on delete restrict,
    constraint fighters_fight_id_foreign_key foreign key (fight_id)
        references epic_fight(id) on delete restrict
);

create table if not exists have_powers (
    id                      INT generated always as identity primary key,
    power_id                INT not null,
    hero_id                 INT not null,
    description_of_power    text not null,

    constraint have_powers_hero_id_foreign_key foreign key (hero_id)
        references hero(id) on delete restrict,
    constraint have_powers_power_id_foreign_key foreign key (power_id)
        references super_powers(id) on delete restrict
);

create table if not exists team (
    id              INT generated always as identity primary key,
    name_team       varchar(40) not null,
    hero_id         INT not null,
    type_team       varchar(15) not null,
    role_member     varchar(20) not null,

    constraint team_type_team_length check (length(type_team) <= 15),
    constraint team_name_team_length check (length(name_team) <= 40),
    constraint team_role_member_length check (length(role_member) <= 20),

    constraint team_type_team_values check (type_team in ('Герои', 'Злодеи', 'Нейтралы')),

    constraint team_hero_id_foreign_key foreign key (hero_id)
        references hero(id) on delete restrict
);