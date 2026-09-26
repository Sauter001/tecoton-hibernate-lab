-- SELECT c FROM SlotClaim c WHERE TYPE(c) = SlotWaiting
select sc1_0.id,sc1_0.clazz_,sc1_0.date,sc1_0.member_id,sc1_0.store_id,sc1_0.theme_id,sc1_0.time_id,sc1_0.created_at from (select id, date, member_id, store_id, theme_id, time_id, created_at, 2 as clazz_ from slot_waiting) sc1_0 where sc1_0.clazz_=2
