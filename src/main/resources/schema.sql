create table if not exists users (
  user_id int generated always as identity primary key,
  username varchar(255) unique not null,
  password varchar(255) not null,
  created_at timestamp default current_timestamp,
  updated_at timestamp default current_timestamp
);

create table if not exists exercises (
  exercise_id int generated always as identity primary key,
  exercise_name varchar(255) unique not null,
  exercise_description text,
  created_at timestamp default current_timestamp,
  updated_at timestamp default current_timestamp
);

create table if not exists training_plans (
  training_plan_id int generated always as identity primary key,
  training_plan_name varchar(255) not null,
  training_plan_description text,
  user_id int not null,
  foreign key (user_id) references users(user_id),
  created_at timestamp default current_timestamp,
  updated_at timestamp default current_timestamp
);

create table if not exists training_days (
  training_day_id int generated always as identity primary key,
  training_plan_id int not null,
  training_day_name varchar(255) not null,
  order_number int not null,
  foreign key (training_plan_id) references training_plans(training_plan_id) on delete cascade,
  created_at timestamp default current_timestamp,
  updated_at timestamp default current_timestamp
);

create table if not exists training_day_exercise (
  training_day_exercise_id int generated always as identity primary key,
  training_day_id int not null,
  exercise_id int not null,
  foreign key (training_day_id) references training_days(training_day_id) on delete cascade,
  foreign key (exercise_id) references exercises(exercise_id),
  created_at timestamp default current_timestamp,
  updated_at timestamp default current_timestamp
);

create table if not exists workouts (
  workout_id int generated always as identity primary key,
  workout_date date not null,
  workout_name varchar(255) not null,
  user_id int not null,
  training_plan_id int not null,
  foreign key (user_id) references users(user_id) on delete cascade,
  foreign key (training_plan_id) references training_plans(training_plan_id) on delete cascade,
  created_at timestamp default current_timestamp,
  updated_at timestamp default current_timestamp
);

create table if not exists workout_exercises (
  workout_exercise_id int generated always as identity primary key,
  workout_id int not null,
  exercise_id int not null,
  notes text,
  foreign key (workout_id) references workouts(workout_id) on delete cascade,
  foreign key (exercise_id) references exercises(exercise_id),
  created_at timestamp default current_timestamp,
  updated_at timestamp default current_timestamp
);

create table if not exists sets (
  set_id int generated always as identity primary key,
  workout_exercise_id int not null,
  weight float not null,
  reps int not null,
  set_order int not null,
  foreign key (workout_exercise_id) references workout_exercises(workout_exercise_id) on delete cascade,
  created_at timestamp default current_timestamp,
  updated_at timestamp default current_timestamp
);
