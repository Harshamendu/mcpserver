-- public.service definition

-- Drop table

-- DROP TABLE public.service;

CREATE TABLE public.service (
	id smallserial NOT NULL,
	"name" varchar(128) NOT NULL,
	short_name varchar(8) NOT NULL,
	display_name varchar(256) NOT NULL,
	code varchar(16) NOT NULL,
	CONSTRAINT service_code_key UNIQUE (code),
	CONSTRAINT service_display_name_key UNIQUE (display_name),
	CONSTRAINT service_name_key UNIQUE (name),
	CONSTRAINT service_pkey PRIMARY KEY (id),
	CONSTRAINT service_short_name_key UNIQUE (short_name)
);

-- public.country definition

-- Drop table

-- DROP TABLE public.country;

CREATE TABLE public.country (
	id smallserial NOT NULL,
	"name" varchar(1024) NOT NULL,
	official_name text NULL,
	alpha_2 varchar(2) NOT NULL,
	alpha_3 varchar(3) NOT NULL,
	"numeric" int4 NOT NULL,
	region bpchar(2) NULL,
	CONSTRAINT country_alpha_2_key UNIQUE (alpha_2),
	CONSTRAINT country_alpha_3_key UNIQUE (alpha_3),
	CONSTRAINT country_name_key UNIQUE (name),
	CONSTRAINT country_numeric_key UNIQUE ("numeric"),
	CONSTRAINT country_pkey PRIMARY KEY (id)
);

-- public.platform definition

-- Drop table

-- DROP TABLE public.platform;

CREATE TABLE public.platform (
	id smallserial NOT NULL,
	"name" varchar(128) NOT NULL,
	display_name varchar(128) NOT NULL,
	CONSTRAINT platform_display_name_key UNIQUE (display_name),
	CONSTRAINT platform_name_key UNIQUE (name),
	CONSTRAINT platform_pkey PRIMARY KEY (id)
);

-- public.currency definition

-- Drop table

-- DROP TABLE public.currency;

CREATE TABLE public.currency (
	id smallserial NOT NULL,
	"name" varchar(1024) NOT NULL,
	alpha_3 varchar(3) NOT NULL,
	"numeric" int4 NOT NULL,
	CONSTRAINT currency_alpha_3_key UNIQUE (alpha_3),
	CONSTRAINT currency_name_key UNIQUE (name),
	CONSTRAINT currency_numeric_key UNIQUE ("numeric"),
	CONSTRAINT currency_pkey PRIMARY KEY (id)
);


-- public.sku_currency definition

-- Drop table

-- DROP TABLE public.sku_currency;

CREATE TABLE public.sku_currency (
	sku_id int4 NOT NULL,
	currency_id int2 NOT NULL,
	price numeric(15, 6) DEFAULT 0 NULL
);




-- public."planfrequencyenum" definition

-- DROP TYPE public."planfrequencyenum";

CREATE TYPE public."planfrequencyenum" AS ENUM (
	'monthly',
	'annual',
	'one_time',
	'bimonthly');

-- public."skustatusenum" definition

-- DROP TYPE public."skustatusenum";

CREATE TYPE public."skustatusenum" AS ENUM (
	'active',
	'legacy');


-- public.sku definition

-- Drop table

-- DROP TABLE public.sku;

CREATE TABLE public.sku (
	id serial4 NOT NULL,
	"name" varchar(128) NOT NULL,
	long_name varchar(256) NULL,
	legacy_cisco_name varchar(128) NULL,
	legacy_stripe_name varchar(128) NULL,
	price numeric(15, 6) NOT NULL,
	trial_period int2 NOT NULL,
	description text NULL,
	currency_id int2 NOT NULL,
	frequency public."planfrequencyenum" NULL,
	platform_id int2 NOT NULL,
	service_id int2 NOT NULL,
	status public."skustatusenum" NULL,
	is_qc bool NULL,
	store_api_version int2 NULL,
	tier varchar(64) NULL,
	CONSTRAINT sku_name_key UNIQUE (name),
	CONSTRAINT sku_pkey PRIMARY KEY (id)
);


-- public.sku foreign keys

ALTER TABLE public.sku ADD CONSTRAINT sku_currency_id_fkey FOREIGN KEY (currency_id) REFERENCES public.currency(id);
ALTER TABLE public.sku ADD CONSTRAINT sku_platform_id_fkey FOREIGN KEY (platform_id) REFERENCES public.platform(id);
ALTER TABLE public.sku ADD CONSTRAINT sku_service_id_fkey FOREIGN KEY (service_id) REFERENCES public.service(id);


-- public.sku_currency foreign keys

ALTER TABLE public.sku_currency ADD CONSTRAINT sku_currency_fk1 FOREIGN KEY (sku_id) REFERENCES public.sku(id);
ALTER TABLE public.sku_currency ADD CONSTRAINT sku_currency_fk2 FOREIGN KEY (currency_id) REFERENCES public.currency(id);



-- public.sku_country definition

-- Drop table

-- DROP TABLE public.sku_country;

CREATE TABLE public.sku_country (
	sku_id int2 NOT NULL,
	country_id int2 NOT NULL,
	CONSTRAINT sku_country_pkey PRIMARY KEY (sku_id, country_id)
);


-- public.sku_country foreign keys

ALTER TABLE public.sku_country ADD CONSTRAINT sku_country_country_id_fkey FOREIGN KEY (country_id) REFERENCES public.country(id);
ALTER TABLE public.sku_country ADD CONSTRAINT sku_country_sku_id_fkey FOREIGN KEY (sku_id) REFERENCES public.sku(id);


-- public.account_platform definition

-- Drop table

-- DROP TABLE public.account_platform;

CREATE TABLE public.account_platform (
	platform_id int2 NOT NULL,
	user_id int4 NOT NULL,
	source_platform_id varchar(256) NULL
);
CREATE INDEX account_platform_source_platform_id_default_idx_2 ON public.account_platform USING btree (source_platform_id);
CREATE INDEX account_platform_source_platform_id_idx ON public.account_platform USING btree (source_platform_id);
CREATE INDEX account_platform_source_platform_id_idx_2 ON public.account_platform USING btree (source_platform_id varchar_pattern_ops);
CREATE INDEX account_platform_source_platform_id_lower_idx_2 ON public.account_platform USING btree (lower((source_platform_id)::text) varchar_pattern_ops);
CREATE INDEX account_platform_user_id_idx ON public.account_platform USING btree (user_id);


-- public.account_platform foreign keys

ALTER TABLE public.account_platform ADD CONSTRAINT account_platform_platform_id_fkey FOREIGN KEY (platform_id) REFERENCES public.platform(id);

