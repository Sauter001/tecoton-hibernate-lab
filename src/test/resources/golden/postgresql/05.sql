-- SELECT r FROM Reservation r WHERE r.date = :date (setMaxResults(10))
select r1_0.id,r1_0.date,r1_0.member_id,r1_0.store_id,r1_0.theme_id,r1_0.time_id from reservation r1_0 where r1_0.date=? fetch first ? rows only
