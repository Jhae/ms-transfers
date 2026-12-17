--liquibase formatted sql

--changeset Jhonatan Arones:1
--comment: Creacion de tabla transfers y commissions
create table transfers(
	id                  BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	trx                 VARCHAR(50) NOT NULL UNIQUE,
	cli_id              BIGINT NOT NULL,
	type                VARCHAR(20) NOT NULL CHECK (type IN ('PROPIA', 'TERCEROS', 'INTERBANCARIA')),
	cli_full_name       VARCHAR(100) NOT NULL,
	ori_acc_number      VARCHAR(20) NOT NULL,
	ori_currency        VARCHAR(3) NOT NULL CHECK (ori_currency IN ('USD', 'PEN')),
	ori_total_debited   NUMERIC(12, 2) NOT NULL CHECK (ori_total_debited > 0),
	amount              NUMERIC(12, 2) NOT NULL CHECK (amount > 0),
	requested_currency  VARCHAR(3) NOT NULL CHECK (requested_currency IN ('USD', 'PEN')),
	dest_full_name      VARCHAR(100) NOT NULL,
	dest_acc_number     VARCHAR(20),
	dest_cci            VARCHAR(20),
	dest_currency       VARCHAR(3) NOT NULL CHECK (dest_currency IN ('USD', 'PEN')),
	created_at          TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

create table commissions(
	id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	transfer_id BIGINT NOT NULL,
	code        VARCHAR(20) NOT NULL,
	amount      NUMERIC(12, 2) NOT NULL CHECK (amount > 0),
	created_at  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
alter table commissions add foreign key(transfer_id) references transfers(id);

--rollback DELETE FROM transfers;
--rollback DELETE FROM commissions;
