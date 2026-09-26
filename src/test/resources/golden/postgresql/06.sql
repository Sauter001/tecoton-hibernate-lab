-- SELECT r FROM Reservation r JOIN FETCH r.theme
select r1_0.id,r1_0.date,r1_0.member_id,r1_0.store_id,t1_0.id,t1_0.description,t1_0.name,r1_0.time_id from reservation r1_0 join theme t1_0 on t1_0.id=r1_0.theme_id
