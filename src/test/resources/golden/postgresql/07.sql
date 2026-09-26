-- SELECT r FROM Reservation r JOIN FETCH r.waitings
select r1_0.id,r1_0.date,r1_0.member_id,r1_0.store_id,r1_0.theme_id,r1_0.time_id,w1_0.reservation_id,w1_0.id,w1_0.created_at,w1_0.member_id from reservation r1_0 join reservation_wait w1_0 on r1_0.id=w1_0.reservation_id
