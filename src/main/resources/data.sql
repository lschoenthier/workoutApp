-- ======= Einmalige (eindeutige) Indizes damit ON CONFLICT greift =======
-- (nur einmal nötig; beim zweiten Start passiert nichts)

create unique index if not exists uq_training_plans_name_user
  on training_plans (training_plan_name, user_id);

create unique index if not exists uq_training_days_plan_name
  on training_days (training_plan_id, training_day_name);

create unique index if not exists uq_tde_day_ex
  on training_day_exercise (training_day_id, exercise_id);

-- exercises.exercise_name ist bereits unique per Schema


-- ======= User (mit BCRYPT-HASH) =======
-- Passwort für 'ludwig' = "secret"
insert into users (username, password)
values ('ludwig', '$2a$10$HtEnbVPy7tFZaDILwdD4P.3WlLF0Kv668fgMf6uCgsl617hReguDq')
on conflict (username) do nothing;


-- ======= Übungen (global, idempotent) =======
insert into exercises (exercise_name) values
 ('Bench Press'),
 ('Overhead Press'),
 ('Incline Dumbbell Press'),
 ('Lat Pulldown'),
 ('Barbell Row'),
 ('Pull-Up'),
 ('Squat'),
 ('Deadlift'),
 ('Leg Press'),
 ('Romanian Deadlift'),
 ('Biceps Curl'),
 ('Triceps Pushdown')
on conflict do nothing;


-- ======= PPL-Plan für User 'ludwig' =======
-- nutzt den user_id via Subselect; keine harten IDs
insert into training_plans (training_plan_name, training_plan_description, user_id)
select 'PPL', 'Push Pull Legs Plan', u.user_id
from users u
where u.username = 'ludwig'
on conflict (training_plan_name, user_id) do nothing;


-- ======= Tage (Push/Pull/Legs) für diesen Plan =======
insert into training_days (training_plan_id, training_day_name, order_number)
select tp.training_plan_id, x.day_name, x.order_no
from training_plans tp
join (values ('Push',1), ('Pull',2), ('Legs',3)) as x(day_name, order_no) on true
where tp.training_plan_name = 'PPL'
  and tp.user_id = (select user_id from users where username='ludwig')
on conflict (training_plan_id, training_day_name) do nothing;


-- ======= Übungszuordnungen: Push =======
insert into training_day_exercise (training_day_id, exercise_id)
select td.training_day_id, e.exercise_id
from training_days td
join exercises e on e.exercise_name in ('Bench Press','Overhead Press','Incline Dumbbell Press','Triceps Pushdown')
where td.training_day_name = 'Push'
  and td.training_plan_id in (
    select training_plan_id
    from training_plans
    where training_plan_name='PPL'
      and user_id = (select user_id from users where username='ludwig')
  )
on conflict (training_day_id, exercise_id) do nothing;


-- ======= Übungszuordnungen: Pull =======
insert into training_day_exercise (training_day_id, exercise_id)
select td.training_day_id, e.exercise_id
from training_days td
join exercises e on e.exercise_name in ('Barbell Row','Lat Pulldown','Pull-Up','Biceps Curl')
where td.training_day_name = 'Pull'
  and td.training_plan_id in (
    select training_plan_id
    from training_plans
    where training_plan_name='PPL'
      and user_id = (select user_id from users where username='ludwig')
  )
on conflict (training_day_id, exercise_id) do nothing;


-- ======= Übungszuordnungen: Legs =======
insert into training_day_exercise (training_day_id, exercise_id)
select td.training_day_id, e.exercise_id
from training_days td
join exercises e on e.exercise_name in ('Squat','Deadlift','Leg Press','Romanian Deadlift')
where td.training_day_name = 'Legs'
  and td.training_plan_id in (
    select training_plan_id
    from training_plans
    where training_plan_name='PPL'
      and user_id = (select user_id from users where username='ludwig')
  )
on conflict (training_day_id, exercise_id) do nothing;
