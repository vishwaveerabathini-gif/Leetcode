# Write your MySQL query statement below
select distinct user_id ,
round(avg(case when activity_type like 'free%' then activity_duration end),2) as trial_avg_duration,
round(avg(case when activity_type like 'paid%' then activity_duration end ),2) as paid_avg_duration  
from UserActivity
group by user_id
having paid_avg_duration is not null and trial_avg_duration is not null;