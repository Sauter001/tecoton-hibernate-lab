-- SELECT c FROM SlotClaim c WHERE TYPE(c) = SlotWaiting
select sc1_0.id,sc1_0.claim_type,sc1_0.date,sc1_0.member_id,sc1_0.store_id,sc1_0.theme_id,sc1_0.time_id,sc1_1.created_at from slot_claim sc1_0 left join slot_waiting sc1_1 on sc1_0.id=sc1_1.id where sc1_0.claim_type='WAITING'
