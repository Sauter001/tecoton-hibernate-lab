-- SELECT r.date, r.theme.name FROM Reservation r
select r1_0.date,t1_0.name from reservation r1_0 join theme t1_0 on t1_0.id=r1_0.theme_id
