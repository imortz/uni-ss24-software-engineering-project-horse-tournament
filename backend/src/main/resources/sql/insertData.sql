-- insert initial test data
-- the IDs are hardcoded to enable references between further test data
-- negative IDs are used to not interfere with user-entered data and allow clean deletion of test data

SET
REFERENTIAL_INTEGRITY FALSE;
DELETE
FROM tournament
WHERE id < 0;
DELETE
FROM horse
WHERE id < 0;
DELETE
FROM breed
WHERE id < 0;
DELETE
FROM standing
WHERE participant_id < 0;
DELETE
FROM participant
WHERE id < 0;
SET
REFERENTIAL_INTEGRITY TRUE;


INSERT INTO breed (id, name)
VALUES (-1, 'Andalusian'),
       (-2, 'Appaloosa'),
       (-3, 'Arabian'),
       (-4, 'Belgian Draft'),
       (-5, 'Connemara Pony'),
       (-6, 'Dartmoor Pony'),
       (-7, 'Friesian'),
       (-8, 'Haflinger'),
       (-9, 'Hanoverian'),
       (-10, 'Icelandic Horse'),
       (-11, 'Lipizzaner'),
       (-12, 'Oldenburg'),
       (-13, 'Paint Horse'),
       (-14, 'Quarter Horse'),
       (-15, 'Shetland Pony'),
       (-16, 'Tinker'),
       (-17, 'Trakehner'),
       (-18, 'Warmblood'),
       (-19, 'Welsh Cob'),
       (-20, 'Welsh Pony');

-- Füge Pferdedaten hinzu
INSERT INTO horse (id, name, sex, date_of_birth, height, weight, breed_id)
VALUES (-1, 'Wendy', 'FEMALE', '2019-08-05', 1.40, 380, -15),
       (-2, 'Hugo', 'MALE', '2020-02-20', 1.20, 320, -20),
       (-3, 'Bella', 'FEMALE', '2005-04-08', 1.45, 550, -1),
       (-4, 'Thunder', 'MALE', '2008-07-15', 1.60, 600, -2),
       (-5, 'Luna', 'FEMALE', '2012-11-22', 1.65, 650, -3),
       (-6, 'Apollo', 'MALE', '2003-09-03', 1.52, 500, -4),
       (-7, 'Sophie', 'FEMALE', '2010-06-18', 1.70, 700, -5),
       (-8, 'Max', 'MALE', '2006-03-27', 1.55, 580, -6),
       (-9, 'Bella', 'FEMALE', '2002-08-09', 1.48, 520, -7),
       (-10, 'Rocky', 'MALE', '2013-05-05', 1.55, 620, -8),
       (-11, 'Daisy', 'FEMALE', '2007-02-12', 1.30, 350, -9),
       (-12, 'Charlie', 'MALE', '2011-09-21', 1.68, 680, -10),
       (-13, 'Ruby', 'FEMALE', '2004-07-30', 1.10, 280, -11),
       (-14, 'Duke', 'MALE', '2009-03-14', 1.75, 800, -12),
       (-15, 'Rosie', 'FEMALE', '2001-12-08', 1.57, 590, -13),
       (-16, 'Jack', 'MALE', '2014-10-25', 1.52, 560, -14),
       (-17, 'Lilly', 'FEMALE', '2008-06-03', 1.40, 400, -15),
       (-18, 'Sam', 'MALE', '2010-01-17', 1.65, 650, -16),
       (-19, 'Misty', 'FEMALE', '2005-11-09', 1.25, 320, -17),
       (-20, 'Max', 'MALE', '2012-08-29', 1.72, 670, -18),
       (-21, 'Bella', 'FEMALE', '2003-07-06', 1.50, 580, -19),
       (-22, 'Rocky', 'MALE', '2007-04-12', 1.40, 450, -1),
       (-23, 'Misty', 'FEMALE', '2015-03-12', 1.32, 360, -7),
       (-24, 'Rocky', 'MALE', '2018-08-19', 1.42, 480, -6),
       (-25, 'Lucky', 'MALE', '2019-05-25', 1.58, 620, -5),
       (-26, 'Daisy', 'FEMALE', '2017-12-01', 1.28, 340, -9),
       (-27, 'Buddy', 'MALE', '2016-09-14', 1.68, 700, -10),
       (-28, 'Molly', 'FEMALE', '2014-04-03', 1.55, 580, -13),
       (-29, 'Cody', 'MALE', '2019-11-30', 1.45, 550, -2),
       (-30, 'Rosie', 'FEMALE', '2016-06-28', 1.52, 520, -14),
       (-31, 'Leo', 'MALE', '2017-03-05', 1.70, 720, -8),
       (-32, 'Luna', 'FEMALE', '2018-10-10', 1.62, 670, -19);


INSERT INTO tournament (id, name, start_date, end_date)
VALUES (-1, 'Tournament 1', '2023-11-20', '2023-11-24'),
       (-2, 'Tournament 2', '2023-11-25', '2023-11-30'),
       (-3, 'Tournament 3', '2023-12-10', '2023-12-20'),
       (-4, 'Tournament 4', '2024-01-20', '2024-02-01'),
       (-5, 'Tournament 5', '2024-02-20', '2024-02-27');

INSERT INTO participant (id, horse_id, tournament_id)
VALUES (-1, -1, -1),
       (-2, -2, -1),
       (-3, -3, -1),
       (-4, -4, -1),
       (-5, -5, -1),
       (-6, -6, -1),
       (-7, -7, -1),
       (-8, -8, -1),
       (-9, -9, -2),
       (-10, -10, -2),
       (-11, -11, -2),
       (-12, -12, -2),
       (-13, -13, -2),
       (-14, -14, -2),
       (-15, -15, -2),
       (-16, -16, -2),
       (-25, -1, -3),
       (-26, -2, -3),
       (-27, -3, -3),
       (-28, -4, -3),
       (-29, -5, -3),
       (-30, -6, -3),
       (-31, -7, -3),
       (-32, -8, -3),
       (-33, -1, -4),
       (-34, -2, -4),
       (-35, -3, -4),
       (-36, -4, -4),
       (-37, -5, -4),
       (-38, -6, -4),
       (-39, -7, -4),
       (-40, -8, -4),
       (-41, -9, -5),
       (-42, -10, -5),
       (-43, -11, -5),
       (-44, -12, -5),
       (-45, -13, -5),
       (-46, -14, -5),
       (-47, -15, -5),
       (-48, -16, -5);

INSERT INTO standing (participant_id, entry_number, round_reached)
VALUES (-1, 1, 0),
       (-2, 2, 3),
       (-3, 3, 0),
       (-4, 4, 1),
       (-5, 5, 0),
       (-6, 6, 2),
       (-7, 7, 0),
       (-8, 8, 1),

       (-9, 1, 0),
       (-10, 2, 1),
       (-11, 3, 0),
       (-12, 4, 3),
       (-13, 5, 0),
       (-14, 6, 2),
       (-15, 7, 0),
       (-16, 8, 1),

       (-25, 1, 1),
       (-26, 2, 0),
       (-27, 3, 3),
       (-28, 4, 0),
       (-29, 5, 0),
       (-30, 6, 1),
       (-31, 7, 0),
       (-32, 8, 2),

       (-33, 1, 1),
       (-34, 2, 0),
       (-35, 3, 0),
       (-36, 4, 3),
       (-37, 5, 0),
       (-38, 6, 2),
       (-39, 7, 0),
       (-40, 8, 1),

       (-41, 1, 0),
       (-42, 2, 2),
       (-43, 3, 0),
       (-44, 4, 1),
       (-45, 5, 0),
       (-46, 6, 3),
       (-47, 7, 0),
       (-48, 8, 1);
