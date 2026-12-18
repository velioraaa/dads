CREATE TABLE public.account (
	id uuid DEFAULT gen_random_uuid() NOT NULL,
	email varchar NOT NULL,
	"password" varchar NOT NULL,
	CONSTRAINT account_pkey PRIMARY KEY (id)
);

CREATE TABLE public.card (
	id uuid DEFAULT gen_random_uuid() NOT NULL,
	"name" varchar NOT NULL,
	mana_cost varchar NULL,
	card_type varchar NULL,
	set_title varchar NULL,
	oracle_text varchar NULL,
	power int4 NULL,
	toughness int4 NULL,
	abilities json NULL,
	equipment json NULL,
	inventory json NULL,
	CONSTRAINT card_pkey PRIMARY KEY (id)
);

CREATE TABLE public."group" (
	id serial4 NOT NULL,
	"name" varchar NOT NULL,
	CONSTRAINT group_pkey PRIMARY KEY (id)
);

CREATE TABLE public.game_lobby (
	id uuid DEFAULT gen_random_uuid() NOT NULL,
	server_id inet NOT NULL,
	account_id uuid NOT NULL,
	CONSTRAINT game_lobby_pkey PRIMARY KEY (id),
	CONSTRAINT game_lobby_account_id_fkey FOREIGN KEY (account_id) REFERENCES public.account(id)
);

CREATE TABLE public.game_session (
	lobby_id uuid NULL,
	student_id uuid NULL,
	CONSTRAINT game_session_student_id_key UNIQUE (student_id),
	CONSTRAINT game_session_lobby_id_fkey FOREIGN KEY (lobby_id) REFERENCES public.game_lobby(id)
);

CREATE TABLE public.student (
	id uuid DEFAULT gen_random_uuid() NOT NULL,
	account_id uuid NULL,
	username varchar NOT NULL,
	firstname varchar NULL,
	lastname varchar NULL,
	group_id int4 NULL,
	card_id uuid NULL,
	CONSTRAINT student_pkey PRIMARY KEY (id),
	CONSTRAINT student_account_id_fkey FOREIGN KEY (account_id) REFERENCES public.account(id),
	CONSTRAINT student_card_id_fkey FOREIGN KEY (card_id) REFERENCES public.card(id),
	CONSTRAINT student_group_id_fkey FOREIGN KEY (group_id) REFERENCES public."group"(id)
);

CREATE TABLE public.student_game_session (
	student_id uuid NOT NULL,
	game_session_student_id uuid NOT NULL,
	CONSTRAINT student_game_session_pkey PRIMARY KEY (student_id, game_session_student_id),
	CONSTRAINT student_game_session_game_session_student_id_fkey FOREIGN KEY (game_session_student_id) REFERENCES public.game_session(student_id),
	CONSTRAINT student_game_session_student_id_fkey FOREIGN KEY (student_id) REFERENCES public.student(id)
);

CREATE TABLE public."match" (
	id serial4 NOT NULL,
	start_time timestamp NULL,
	end_time timestamp NULL,
	lobby_id uuid NULL,
	winner_id uuid NULL,
	CONSTRAINT match_pkey PRIMARY KEY (id),
	CONSTRAINT match_lobby_id_fkey FOREIGN KEY (lobby_id) REFERENCES public.game_lobby(id),
	CONSTRAINT match_winner_id_fkey FOREIGN KEY (winner_id) REFERENCES public.student(id)
);