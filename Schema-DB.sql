create table asset (
	id BIGSERIAL primary key ,
	asset_name VARCHAR(150) not null,
	category VARCHAR(30) not null,
	maturity_date DATE,
	last_update TIMESTAMPTZ not null,
	ticker_code VARCHAR(30) not null unique
);


create table dividend_history (
	id BIGSERIAL primary key,
	asset_id BIGINT not null,
	ex_dividend_date DATE not null,
	amount_per_share NUMERIC(18, 6) not null,
	distribution_type varchar(20) not null,
	
	constraint fk_dividend_history_asset
		foreign key (asset_id) references asset(id) on delete cascade,
		
	constraint uq_asset_history
		unique (asset_id, ex_dividend_date, distribution_type)
);

create table daily_quotes_history (
	id BIGSERIAL primary key,
	asset_id BIGINT not null,
	trading_date DATE not null,
	close_price NUMERIC(18, 6) not null,
	adjusted_price NUMERIC(18, 6),
	daily_traded_annual_yield NUMERIC(10, 4),
	log_return NUMERIC(18, 10),
	daily_drawdown NUMERIC(10, 6),
	rolling_volatility_21d NUMERIC(10,6),
	
	constraint fk_daily_quotes_asset
		foreign key (asset_id) references asset(id) on delete cascade,
	
	constraint uq_asset_daily_history
		unique(asset_id, trading_date)
);

create table consolidated_metrics (
	id BIGSERIAL primary key,
	asset_id BIGINT not null unique,
	annual_volatility NUMERIC(10, 6),
	max_drawdown NUMERIC(10, 6),
	sharpe_index NUMERIC(10, 6),
	beta NUMERIC(10, 6),
	ibov_correlation NUMERIC(10, 6),
	win_rate NUMERIC(10, 6),
	dividend_yield_12m NUMERIC(10, 6),
	update_dt TIMESTAMPTZ not null,
	
	constraint fk_asset_metrics
		foreign key (asset_id) references asset(id) on delete cascade
);

create table national_holidays(
	holiday_date DATE primary key,
	holiday_name VARCHAR(100) not null
);

create table macroeconomic_indicators (
	reference_date DATE primary key,
	daily_selic_rate NUMERIC(18, 10),
	daily_selic_factor NUMERIC(18, 10),
	daily_cdi_rate NUMERIC(18, 10),
	daily_cdi_factor NUMERIC(18, 10),
	monthly_ipca NUMERIC(10, 4)
);

select * from asset;
