-- === USERS ===
INSERT INTO users (id, username) VALUES (1, 'alice');
INSERT INTO users (id, username) VALUES (2, 'bob');
INSERT INTO users (id, username) VALUES (3, 'charlie');
INSERT INTO users (id, username) VALUES (4, 'diana');

-- === CONTESTS ===
INSERT INTO contest (id, name, description, start_time, end_time)
VALUES (1, 'September Challenge', 'Solve basic programming problems in September Challenge!', CURRENT_TIMESTAMP, DATEADD('HOUR', 3, CURRENT_TIMESTAMP));

INSERT INTO contest (id, name, description, start_time, end_time)
VALUES (2, 'October Challenge', 'Sharpen your problem-solving skills in October Challenge!', DATEADD('DAY', 1, CURRENT_TIMESTAMP), DATEADD('HOUR', 27, CURRENT_TIMESTAMP));

-- === PROBLEMS (3 per contest) ===
-- Contest 1 Problems
INSERT INTO problem (id, title, description, contest_id, memory_limit_mb, time_limit_seconds)
VALUES
(1, 'Sum of Two Numbers', 'Given two integers, print their sum.', 1, 256, 1),
(2, 'Maximum of Two Numbers', 'Given two integers, print the larger one.', 1, 256, 1),
(3, 'Check Even or Odd', 'Given an integer, print "Even" if it is even, otherwise "Odd".', 1, 256, 1);


-- Contest 2 Problems
INSERT INTO problem (id, title, description, contest_id, memory_limit_mb, time_limit_seconds) VALUES
(4, 'Multiply Two Numbers', 'Given two integers, print their product.', 2, 256, 1),
(5, 'Factorial of a Number', 'Given an integer N, print its factorial.', 2, 256, 1),
(6, 'Reverse a String', 'Given a string, print it in reverse order.', 2, 256, 1);

-- === TEST CASES ===
-- Contest 1 Problem 1
INSERT INTO test_case (id, input_data, expected_output, problem_id, hidden, points) VALUES
(1, '2 3', '5', 1, false, 1),
(2, '10 20', '30', 1, true, 2);

-- Contest 1 Problem 2
INSERT INTO test_case (id, input_data, expected_output, problem_id, hidden, points) VALUES
(3, '2 3', '3', 2, false, 1),
(4, '10 20', '20', 2, true, 2);

-- Contest 1 Problem 3
INSERT INTO test_case (id, input_data, expected_output, problem_id, hidden, points) VALUES
(5, '4', 'Even', 3, false, 1),
(6, '7', 'Odd', 3, true, 2);

-- Contest 2 Problem 1
INSERT INTO test_case (id, input_data, expected_output, problem_id, hidden, points) VALUES
(7, '2 3', '6', 4, false, 1),
(8, '10 20', '200', 4, true, 2);

-- Contest 2 Problem 2
INSERT INTO test_case (id, input_data, expected_output, problem_id, hidden, points) VALUES
(9, '5', '120', 5, false, 1),
(10, '3', '6', 5, true, 2);

-- Contest 2 Problem 3
INSERT INTO test_case (id, input_data, expected_output, problem_id, hidden, points) VALUES
(11, 'hello', 'olleh', 6, false, 1),
(12, 'abcd', 'dcba', 6, true, 2);

-- === PARTICIPANTS ===
INSERT INTO contest_user (contest_id, user_id) VALUES
(1, 1), -- alice in contest 1
(1, 2), -- bob in contest 1
(2, 2), -- bob in contest 2
(2, 3), -- charlie in contest 2
(2, 4); -- diana in contest 2
