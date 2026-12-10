# Write your MySQL query statement below
select distinct(stock_name),sum(case when operation like '%buy' then -price else +price end) as capital_gain_loss from Stocks group by stock_name;