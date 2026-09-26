-- SELECT r FROM Reservation r WHERE r.theme.name = :name AND r.date >= :from
select r1_0.id,r1_0.date,r1_0.member_id,r1_0.store_id,r1_0.theme_id,r1_0.time_id from reservation r1_0 join theme t1_0 on t1_0.id=r1_0.theme_id where t1_0.name=? and r1_0.date>=?
