---------------------------------------------------------------------------------------------------------------------------------------------------
/* 2016-10-06
 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*CZ:110, SK:120, MTL:130, SLP:140, GA:150,BRZ:160, CSC:200*/
insert into tacomp(comp_no, description, ct_path, init_ct_path_yn) 
values('110','Hyundai Dymos', 'dymos','Y');

update TABATPGM set comp_no='110';
update TACDUSRD set comp_no='110';
update TACDUSRM set comp_no='110';
update TACONFIG set comp_no='110';
update TAIFAUTH set comp_no='110';
update TAIFMSTR set comp_no='110';
update TAUSRGRP set comp_no='110';
update TAUSRGRPBTN set comp_no='110';
update TAUSRGRPMENU set comp_no='110';


/*
delete from tacdsysm;
insert into tacdsysm select * from tacdsysm_en;
delete from tacdsysd;
insert into tacdsysd select * from tacdsysd_en;
*/

/*체코: CZ, 슬로박:SK  몬테레이: MTL, SLP:SLP , 조지아:GA,브라질:BRZ  사천: CSC*/
     insert into TAPLANT(comp_no, plant, description) values('110','CZ', 'CZ Plant');
     delete from  TACDSYSD where list_type = 'PLANT';
     INSERT INTO TACDSYSD(CDSYSD_ID,CDSYSM_ID,LIST_TYPE,CDSYSD_NO,DESCRIPTION,ORD_NO,IS_USE,REMARK)
     VALUES(SQACDSYSD_ID.NEXTVAL,(SELECT AA.CDSYSM_ID FROM TACDSYSM AA WHERE LIST_TYPE= 'PLANT'),'PLANT', 'CZ', 'CZ Plant', '010', 'Y', 'CZ Plant');

 insert into TAWAREHOUSE(comp_no, wcode_id, wcode, wname,wh_type,is_use,plant, wh_categ)
 values('110',sqawcode_id.nextval,'1101','S/Parts','LEGACY','Y','CZ','PART');

 insert into TAWAREHOUSE(comp_no, wcode_id, wcode, wname,wh_type,is_use,plant, wh_categ)
 values('110',sqawcode_id.nextval,'2101','Tools','MWARE','Y','CZ','TOOL');
