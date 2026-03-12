---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-11   박철완 최초 생성*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maBatchMngList') ,(select aa.page_id from tapage aa where aa.file_name = 'maBatchMngDetail') ,'10','Y','LABEL','programName'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maBdPointList') ,(select aa.page_id from tapage aa where aa.file_name = 'maBdPointDetail') ,'10','Y','LABEL','woNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maBtnMngList') ,(select aa.page_id from tapage aa where aa.file_name = 'maBtnMngDetail') ,'10','Y','TAB','maBtnMngDetail'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maCdSysCodeList') ,(select aa.page_id from tapage aa where aa.file_name = 'maCdSysCodeDetail') ,'10','Y','TAB','maCdSysCodeDetail'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maCdSysDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maCdSysCodeList') ,'10','Y','TAB','maCdSysCodeList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maCdSysList') ,(select aa.page_id from tapage aa where aa.file_name = 'maCdSysDetail') ,'10','Y','LABEL','cdType'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maCdUsrCdList') ,(select aa.page_id from tapage aa where aa.file_name = 'maCdUsrCdDetail') ,'10','Y','LABEL','cdUsrdCode'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maCdUsrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maCdUsrCdList') ,'10','Y','TAB','maCdUsrCdList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maCdUsrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maCdUsrDetail') ,'10','Y','LABEL','dirType'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maConfigList') ,(select aa.page_id from tapage aa where aa.file_name = 'maConfigDetail') ,'10','Y','TAB','maConfigDetail'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maDeptList') ,(select aa.page_id from tapage aa where aa.file_name = 'maDeptDetail') ,'10','Y','LABEL','deptNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maDocCntrCdDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'10','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maDocCntrCdList') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocCntrCdDetail') ,'10','Y','LABEL','docCntrNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maDocCntrEcDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'20','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maDocCntrEcList') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocCntrEcDetail') ,'10','Y','LABEL','docCntrNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maDocImgList') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocImgDetail') ,'10','Y','TAB','maDocImgDetail'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibDetail') ,'10','Y','TAB','maDocLibDetail'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEmpList') ,(select aa.page_id from tapage aa where aa.file_name = 'maEmpDetail') ,'10','Y','LABEL','empNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqCatalogDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqCtgAsmbList') ,'10','Y','TAB','maEqCtgAsmbList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqCatalogDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqCtgPartList') ,'20','Y','TAB','maEqCtgPartList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqCatalogList') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqCatalogDetail') ,'10','Y','LABEL','ctgCode'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqCtgAsmbList') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqCtgAsmbDetail') ,'10','Y','LABEL','ctgAsmbName'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqCtgPartList') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqCtgPartDetail') ,'10','Y','LABEL','partCode'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqLocList') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqLocDetail') ,'10','Y','LABEL','eqLocNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMngList') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqMngDetail') ,'10','Y','MENU','maEqMngList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrAsmbList') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqMstrAsmbDetail') ,'10','Y','TAB','maEqMstrAsmbList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrAssetList') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqMstrAssetDetail') ,'10','Y','LABEL','assetNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'70','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqMstrAsmbList') ,'30','Y','TAB','maEqMstrAsmbList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqMstrAssetList') ,'40','Y','TAB','maEqMstrAssetList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqMstrPartList') ,'20','Y','TAB','maEqMstrPartList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqMstrSpecList') ,'10','Y','TAB','maEqMstrSpecList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqMstrVendorList') ,'50','Y','TAB','maEqMstrVendorList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqNotesAppList') ,'60','Y','TAB','maEqNotesAppList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrHistList') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqMstrHistDetail') ,'10','Y','LABEL','equipment'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqMstrDetail') ,'10','Y','LABEL','equipment'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrPartList') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqMstrPartDetail') ,'10','Y','TAB','maEqMstrPartList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrSpecList') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqMstrSpecDetail') ,'10','Y','TAB','maEqMstrSpecList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrVendorList') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqMstrVendorDetail') ,'10','Y','TAB','maEqMstrVendorList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqNotesAppList') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqNotesAppDetail') ,'10','Y','LABEL','eqAppId'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maFailureList') ,(select aa.page_id from tapage aa where aa.file_name = 'maFailureDetail') ,'10','Y','LABEL','failureNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maGrdMngColList') ,(select aa.page_id from tapage aa where aa.file_name = 'maGrdMngColDetail') ,'10','Y','LABEL','columnId'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maGrdMngDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maGrdMngColList') ,'10','Y','TAB','maGrdMngColList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maGrdMngList') ,(select aa.page_id from tapage aa where aa.file_name = 'maGrdMngDetail') ,'10','Y','TAB','maGrdMngDetail'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maGrdUsrColList') ,(select aa.page_id from tapage aa where aa.file_name = 'maGrdUsrColDetail') ,'10','Y','LABEL','maGrdMngColList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maGrdUsrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maGrdUsrColList') ,'10','Y','LABEL','maGrdUsrColList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maLangMngList') ,(select aa.page_id from tapage aa where aa.file_name = 'maLangMngDetail') ,'10','Y','TAB','maLangMngDetail'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maLinkMenuList') ,(select aa.page_id from tapage aa where aa.file_name = 'maLinkMenuDetail') ,'10','Y','LABEL','linkedMenuDesc'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maMailDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maMailUsrList') ,'10','Y','LABEL','mailManager'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maMailList') ,(select aa.page_id from tapage aa where aa.file_name = 'maMailDetail') ,'10','Y','LABEL','title'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maMailUsrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maMailUsrDetail') ,'10','Y','LABEL','empNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maMenuMngList') ,(select aa.page_id from tapage aa where aa.file_name = 'maMenuMngDetail') ,'10','Y','TAB','maMenuMngDetail'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maMyInfo') ,(select aa.page_id from tapage aa where aa.file_name = 'maLinkMenuList') ,'20','Y','LABEL','linkedMenuDesc'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maMyInfo') ,(select aa.page_id from tapage aa where aa.file_name = 'maMyMenuList') ,'10','Y','LABEL','maMyUsrList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maMyMenuList') ,(select aa.page_id from tapage aa where aa.file_name = 'maMyMenuDetail') ,'10','Y','LABEL','maMyUsrList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPgMngBtnList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPgMngBtnDetail') ,'10','Y','TAB','maPgMngBtnDetail'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPgMngDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maPgMngBtnList') ,'10','Y','TAB','maPgMngBtnList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPgMngDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maPgMngPageList') ,'20','Y','TAB','maPgMngPageList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPgMngList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPgMngDetail') ,'10','Y','TAB','maPgMngDetail'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPgMngPageList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPgMngPageDetail') ,'10','Y','LABEL','page'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maPmMstrPartList') ,'10','Y','TAB','maPmMstrPartList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maPmMstrPointList') ,'20','Y','TAB','maPmMstrPointList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPmMstrDetail') ,'10','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmMstrPartList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPmMstrPartDetail') ,'10','Y','LABEL','parts'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmMstrPointList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPmMstrPointDetail') ,'10','Y','LABEL','maPmMstrPointList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtBudgetDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maPtDeptBgList') ,'10','Y','TAB','maPtDeptBdList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtBudgetList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPtBudgetDetail') ,'10','Y','LABEL','accntNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtDeptBgList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPtDeptBgDetail') ,'10','Y','LABEL','dept'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'40','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maPtMstrEqPartList') ,'20','Y','TAB','maPtMstrEqPartList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maPtMstrUsedDeptList') ,'30','Y','TAB','maPtMstrUsedDept'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maPtMstrVendorList') ,'10','Y','TAB','maPtMstrVendorList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtMstrEqPartList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPtMstrEqPartDetail') ,'10','Y','TAB','maPtMstrEqPartList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPtMstrDetail') ,'10','Y','LABEL','partNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtMstrUsedDeptList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPtMstrUsedDeptDetail') ,'10','Y','TAB','maPtMstrUsedDept'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtMstrVendorList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPtMstrVendorDetail') ,'10','Y','LABEL','vendorNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtRecList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPtRecDetail') ,'10','Y','LABEL','ptNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtRepAppList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPtRepAppDetail') ,'10','Y','TAB','maPtRepAppList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtRepDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'20','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtRepDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maPtRepAppList') ,'10','Y','TAB','maPtRepAppList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtRepList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPtRepDetail') ,'10','Y','LABEL','ptNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtStckList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPtStckDetail') ,'10','Y','LABEL','partNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtWhList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPtWhDetail') ,'10','Y','LABEL','wcode'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maSesMngList') ,(select aa.page_id from tapage aa where aa.file_name = 'maSesMngDetail') ,'10','Y','TAB','maSesMngDetail'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maUserList') ,(select aa.page_id from tapage aa where aa.file_name = 'maUserDetail') ,'10','Y','LABEL','userId'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maUsrGrpDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maUsrGrpAuthList') ,'10','Y','LABEL','auth'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maUsrGrpList') ,(select aa.page_id from tapage aa where aa.file_name = 'maUsrGrpDetail') ,'10','Y','LABEL','usrGrpNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maVendorList') ,(select aa.page_id from tapage aa where aa.file_name = 'maVendorDetail') ,'10','Y','LABEL','vendorNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoLinepfDayList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoLinepfDayDetail') ,'','Y','LABEL','bmStime'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoLinepfDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoLinepfDayList') ,'10','Y','LABEL','dailyLinePf'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoLinepfList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoLinepfDetail') ,'10','Y','LABEL','dailyLinePf'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoMonthSchedList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoMonthSchedDetail') ,'10','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoMonthWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrDetail') ,'10','Y','LABEL','woNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultCraftList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultCraftDetail') ,'10','Y','LABEL','woCraft'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'40','N','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultCraftList') ,'20','N','TAB','maWoResultCraftList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultFailDetail') ,'10','N','TAB','maWoResultFailDetail'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPartList') ,'30','N','TAB','maWoResultPartList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPointList') ,'40','N','TAB','maWoResultPointList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrDetail') ,'10','Y','LABEL','woNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPartList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPartDetail') ,'10','Y','LABEL','parts'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPointList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPointDetail') ,'10','Y','LABEL','checkPoint'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoYearSchedList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoYearSchedDetail') ,'10','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='maStdPointList'),  (SELECT page_id FROM TAPAGE WHERE file_name='maStdPointDetail'), '10', 'Y', 'LABEL', 'stdPoint2');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-12   노정현 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='maNstGrpList'),  (SELECT page_id FROM TAPAGE WHERE file_name='maNstGrpDetail'), '10', 'Y', 'LABEL', 'lnDown');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-12   노정현 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-16   김정우 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='maStdPointHdrList'),  (SELECT page_id FROM TAPAGE WHERE file_name='maStdPointHdrDetail'), '10', 'Y', 'LABEL', 'stWrkNo');
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='maStdPointHdrDetail'),  (SELECT page_id FROM TAPAGE WHERE file_name='maStdPointList'), '10', 'Y', 'LABEL', 'stdPoint2');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-16   김정우 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-17   노정현 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
   INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
  (SQAPGPAGE_ID.NEXTVAL, (SELECT page_id  FROM TAPAGE WHERE file_name ='maEqDocLibList'), (SELECT page_id  FROM TAPAGE WHERE file_name ='maEqDocLibDetail'), '10', 'Y', 
    'LABEL', 'docNo');
UPDATE TAPGPAGE SET    
    c_page_id     =  (SELECT page_id  FROM TAPAGE WHERE file_name ='maEqDocLibList')
WHERE page_id  = (SELECT page_id  FROM TAPAGE WHERE file_name ='maEqMstrDetail')    
AND c_page_id =  (SELECT page_id  FROM TAPAGE WHERE file_name ='maDocLibList');
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
  (SQAPGPAGE_ID.NEXTVAL, (SELECT page_id  FROM TAPAGE WHERE file_name ='maWoDocLibList'), (SELECT page_id  FROM TAPAGE WHERE file_name ='maWoDocLibDetail'), '10', 'Y', 
    'LABEL', 'docNo');
UPDATE TAPGPAGE SET    
    c_page_id     =  (SELECT page_id  FROM TAPAGE WHERE file_name ='maWoDocLibList')
WHERE page_id  = (SELECT page_id  FROM TAPAGE WHERE file_name ='maWoMstrDetail')    
AND c_page_id =  (SELECT page_id  FROM TAPAGE WHERE file_name ='maDocLibList');
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
  (SQAPGPAGE_ID.NEXTVAL, (SELECT page_id  FROM TAPAGE WHERE file_name ='maPtDocLibList'), (SELECT page_id  FROM TAPAGE WHERE file_name ='maPtDocLibDetail'), '10', 'Y', 
    'LABEL', 'docNo');
UPDATE TAPGPAGE SET    
    c_page_id     =  (SELECT page_id  FROM TAPAGE WHERE file_name ='maPtDocLibList')
WHERE page_id  = (SELECT page_id  FROM TAPAGE WHERE file_name ='maPtMstrDetail')    
AND c_page_id =  (SELECT page_id  FROM TAPAGE WHERE file_name ='maDocLibList');
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
  (SQAPGPAGE_ID.NEXTVAL, (SELECT page_id  FROM TAPAGE WHERE file_name ='maDocImgPopList'), (SELECT page_id  FROM TAPAGE WHERE file_name ='maDocImgPopDetail'), '10', 'Y', 
    'LABEL', 'docNo');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-17   노정현 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-24   김정우 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='maWoResultStPointList'),  (SELECT page_id FROM TAPAGE WHERE file_name='maWoResultStPointDetail'), '10', 'Y', 'LABEL', 'checkPoint');
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='maWoResultMstrDetail'),  (SELECT page_id FROM TAPAGE WHERE file_name='maWoResultStPointList'), '35', 'Y', 'TAB', 'maWoResultStPointList');

update TAPGPAGE set ord_no = 50 where page_id = (SELECT page_id FROM TAPAGE where file_name='maWoResultMstrDetail')
AND c_page_id = (select page_id from TAPAGE where file_name='maDocLibList');
update TAPGPAGE set ord_no = 45 where page_id = (SELECT page_id FROM TAPAGE where file_name='maWoResultMstrDetail')
AND c_page_id = (select page_id from TAPAGE where file_name='maWoResultStPointList');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-24   김정우 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-26   김정우 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='maQnaList'),  (SELECT page_id FROM TAPAGE WHERE file_name='maQnaDetail'), '10', 'Y', 'LABEL', 'questionPoint');
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='maQnaAnsList'),  (SELECT page_id FROM TAPAGE WHERE file_name='maQnaAnsDetail'), '10', 'Y', 'LABEL', 'answerPoint');
 INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='maQnaDetail'),  (SELECT page_id FROM TAPAGE WHERE file_name='maQnaAnsList'), '20', 'Y', 'LABEL', 'answerPoint');
 INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='maQnaDetail'),  (SELECT page_id FROM TAPAGE WHERE file_name='maDocLibList'), '10', 'Y', 'TAB', 'maDocLibList');
 INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='maQnaAnsDetail'),  (SELECT page_id FROM TAPAGE WHERE file_name='maDocLibList'), '10', 'Y', 'TAB', 'maDocLibList');

   ---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-26   김정우 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-30   김정우 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='maPtBuyReqHdrList'),  (SELECT page_id FROM TAPAGE WHERE file_name='maPtBuyReqHdrDetail'), '10', 'Y', 'LABEL', 'reqNo');
   ---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-30   김정우 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-31   이규선 추가작업 시작 */ 
--------------------------------------------------------------------------------------------------------------------------------------------
 INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='maPtPurReqList'),  (SELECT page_id FROM TAPAGE WHERE file_name='maPtPurReqDetail'), '10', 'Y', 'LABEL', 'reqNo');
   
   ---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-31   이규선 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------=======
   ---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-06-01  구매요청 item 탭 페이지 추가 김정우 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='maPtBuyReqHdrDetail'),  (SELECT page_id FROM TAPAGE WHERE file_name='maPtBuyReqList'), '10', 'Y', 'LABEL', 'ptItem');
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)maPtBuyReqList
 VALUES
   (SQAPGPAGE_ID.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='maPtBuyReqList'),  (SELECT page_id FROM TAPAGE WHERE file_name='maPtBuyReqDetail'), '10', 'Y', 'LABEL', 'ptItem');

   ---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-06-01   김정우 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-06-07  김정우 월간작업일정 작업결과 탭페이지  수정 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
   UPDATE  TAPGPAGE SET is_use='Y' where is_use='N' AND page_id = (select page_id FROM TAPAGE where file_name='maWoResultMstrDetail');
   UPDATE TAPGPAGE SET c_page_id=(select page_id FROM TAPAGE where file_name='maWoResultMonthMstrDetail') where page_id =(select page_id FROM TAPAGE where file_name='maWoMonthWoList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMonthCraftList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultMonthCraftDetail') ,'10','Y','LABEL','woCraft'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMonthPartList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultMonthPartDetail') ,'10','Y','LABEL','parts');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMonthPointList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultMonthPointDetail') ,'10','Y','LABEL','checkPoint');  
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES (SQAPGPAGE_ID.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='maWoResultMonthStPointList'),  (SELECT page_id FROM TAPAGE WHERE file_name='maWoResultMonthStPointDetail'), '10', 'Y', 'LABEL', 'checkPoint');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES (SQAPGPAGE_ID.NEXTVAL, (SELECT page_id  FROM TAPAGE WHERE file_name ='maWoMonthDocLibList'), (SELECT page_id  FROM TAPAGE WHERE file_name ='maWoMonthDocLibDetail'), '10', 'Y', 'LABEL', 'docNo');
   
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMonthMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoMonthDocLibList') ,'60','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMonthMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultMonthCraftList') ,'20','Y','TAB','maWoResultCraftList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMonthMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultMonthFailDetail') ,'10','Y','TAB','maWoResultFailDetail'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMonthMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultMonthPartList') ,'30','Y','TAB','maWoResultPartList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMonthMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultMonthPointList') ,'40','Y','TAB','maWoResultPointList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES (SQAPGPAGE_ID.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='maWoResultMonthMstrDetail'),  (SELECT page_id FROM TAPAGE WHERE file_name='maWoResultMonthStPointList'), '50', 'Y', 'TAB', 'maWoResultStPointList');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-06-07  김정우 월간작업일정 작업결과  탭페이지  수정 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-06-13  김정우 예방작업기준서 상세(점검) 점검페이지 탭페이지 추가  수정 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmInsMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maPmMstrPointList') ,'10','Y','TAB','maPmMstrPointList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPmInsMstrDetail') ,'20','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPmRprMstrDetail') ,'30','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPmRplMstrDetail') ,'40','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmRplMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maPmMstrPartList') ,'10','Y','TAB','maPmMstrPartList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPmClnMstrDetail') ,'50','Y','LABEL','pmNo');  
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmClnMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maPmEqClnList') ,'10','Y','TAB','maPmEqClnList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmEqClnList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPmEqClnDetail') ,'10','Y','TAB','maPmEqClnList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPmOilMstrDetail') ,'60','Y','LABEL','pmNo');  
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmOilMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maPmEqOilList') ,'20','Y','TAB','maPmEqOilList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmOilMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maPmOilPartList') ,'10','Y','TAB','maPmMstrPartList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmEqOilList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPmEqOilDetail') ,'10','Y','TAB','maPmEqOilList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmOilPartList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPmOilPartDetail') ,'10','Y','TAB','maPmMstrPartList'); 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-06-13   김정우 예방작업 관련 추가작업 끝 */ 
-------------------------------------------------------------------------------------------------------------------------------------------

/** 2016_06-14 노정현 일일작업일지확인 추가 */
 INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL, (SELECT page_id FROM TAPAGE WHERE file_name='maWoDailyList'), (SELECT page_id FROM TAPAGE WHERE file_name='maWoDailyDetail'), '10', 'Y', 
    'LABEL', 'date');
/** 2016-06-14 김정우 작업결과 상세페이지, 작업자, 점검항목 탭추가,작업설비 시작 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmInsMstrDetail') ,'10','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmInsMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmInsCraftList') ,'10','Y','TAB','maWoResultCraftList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmInsCraftList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmInsCraftDetail') ,'10','Y','LABEL','woCraft');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmInsMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmInsPointList') ,'20','Y','TAB','maPmMstrPointList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmInsPointList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmInsPointDetail') ,'10','Y','LABEL','maPmMstrPointList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRprMstrDetail') ,'30','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRprMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRprCraftList') ,'10','Y','TAB','maWoResultCraftList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRprCraftList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRprCraftDetail') ,'10','Y','LABEL','woCraft');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRplMstrDetail') ,'40','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRplMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRplCraftList') ,'10','Y','TAB','maWoResultCraftList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRplCraftList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRplCraftDetail') ,'10','Y','LABEL','woCraft');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRplMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRplPartList') ,'20','Y','TAB','maWoResultPartList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRplPartList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRplPartDetail') ,'10','Y','LABEL','parts');  
/** 2016-06-14 김정우 작업결과 상세페이지, 작업자, 점검항목 탭추가 끝 */
/** 2016-06-16 김정우 작업결과 상세페이지, 작업자, 점검항목 탭추가 끝 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmClnMstrDetail') ,'50','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmClnMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmClnCraftList') ,'10','Y','TAB','maWoResultCraftList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmClnCraftList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmClnCraftDetail') ,'10','Y','LABEL','woCraft');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmClnMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultClnList') ,'20','Y','TAB','maWoResultClnList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultClnList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultClnDetail') ,'10','Y','TAB','maWoResultClnList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmOilMstrDetail') ,'60','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmOilMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmOilCraftList') ,'10','Y','TAB','maWoResultCraftList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmOilCraftList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmOilCraftDetail') ,'10','Y','LABEL','woCraft');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmOilMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultOilList') ,'20','Y','TAB','maWoResultClnList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultOilList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultOilDetail') ,'10','Y','TAB','maWoResultOilList');
/** 2016-06-16 김정우 작업결과 상세페이지, 작업자, 점검항목 탭추가 끝 */
/** 2016-06-20 김정우 작업결과 상세페이지, 작업자, 점검항목 탭추가 시작*/
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRprMstrDetail') ,'70','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRprMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRprCraftList') ,'10','Y','TAB','maWoResultCraftList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRprCraftList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRprCraftDetail') ,'10','Y','LABEL','woCraft');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRplMstrDetail') ,'80','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRplMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRplCraftList') ,'10','Y','TAB','maWoResultCraftList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRplCraftList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRplCraftDetail') ,'10','Y','LABEL','woCraft');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRplMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRplPartList') ,'20','Y','TAB','maWoResultPartList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRplPartList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRplPartDetail') ,'10','Y','LABEL','parts');  
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmOilMstrDetail') ,'90','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmOilMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmOilCraftList') ,'10','Y','TAB','maWoResultCraftList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmOilCraftList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmOilCraftDetail') ,'10','Y','LABEL','woCraft');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmOilMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmOilPartList') ,'20','Y','TAB','maWoResultPartList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmOilPartList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmOilPartDetail') ,'10','Y','LABEL','parts');  
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRprMstrDetail') ,'100','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRprMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRprCraftList') ,'10','Y','TAB','maWoResultCraftList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRprCraftList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRprCraftDetail') ,'10','Y','LABEL','woCraft');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRplMstrDetail') ,'110','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRplMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRplCraftList') ,'10','Y','TAB','maWoResultCraftList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRplCraftList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRplCraftDetail') ,'10','Y','LABEL','woCraft');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRplMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRplPartList') ,'20','Y','TAB','maWoResultPartList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRplPartList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRplPartDetail') ,'10','Y','LABEL','parts');  
/** 2016-06-20 김정우 작업결과 상세페이지, 작업자, 점검항목 탭추가 끝 */

/** 2016-06-21 김정우 월간작업일정 상세페이지(상세페이지 내 권한 설정을 현재 작업결과와 같음) 시작 */
delete FROM TAPGPAGE where page_id= (SELECT page_id FROM TAPAGE WHERE file_name = 'maWoMonthWoList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoMonthWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmInsMstrDetail') ,'10','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoMonthWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRprMstrDetail') ,'20','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoMonthWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRplMstrDetail') ,'30','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoMonthWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmClnMstrDetail') ,'40','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoMonthWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmOilMstrDetail') ,'50','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoMonthWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRprMstrDetail') ,'60','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoMonthWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRplMstrDetail') ,'70','Y','LABEL','woNo');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoMonthWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmOilMstrDetail') ,'80','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoMonthWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRprMstrDetail') ,'90','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoMonthWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRplMstrDetail') ,'100','Y','LABEL','woNo');
 /** 2016-06-21 김정우 월간작업일정 상세페이지(상세페이지 내 권한 설정을 현재 작업결과와 같음) 끝 */

/** 2016-06-22 노정현 결재 페이지 추가*/

INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'appPrcList'),  (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'appPrcDetail'), '10', 'Y', 
    'LABEL', 'name');
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'appReqDetail'),  (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'appPrcList'), '10', 'Y', 
    'LABEL', 'apprByName');
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maAppLineDetail'),  (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maAppLineUsrList'), '10', 'Y', 
    'LABEL', '');
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maAppLineList'),  (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maAppLineDetail'), '10', 'Y', 
    'LABEL', 'apprLineTitle');
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maAppLineUsrList'),  (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maAppLineUsrDetail'), '10', 'Y', 
    'LABEL', 'name');
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maAppPrcList'),  (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maAppPrcDetail'), '10', 'Y', 
    'LABEL', 'appByHist');
    
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maAppLinePopupList'),  (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maAppLinePopupDetail'), '10', 'Y', 
    'LABEL', 'apprLineTitle');
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maAppLineUsrPopupList'),  (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maAppLineUsrPopupDetail'), '10', 'Y', 
    'LABEL', 'name');
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL , (SELECT page_id FROM TAPAGE WHERE file_name='maWoDailyDetail'),(SELECT page_id FROM TAPAGE WHERE file_name='maAppPrcList') , '10', 'Y', 
    'LABEL', 'appByHist');
  INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL , (SELECT page_id FROM TAPAGE WHERE file_name='appReadyList'),(SELECT page_id FROM TAPAGE WHERE file_name='maWoDailyDetail') , '10', 'Y', 
    'LABEL', 'date');
/** 2016-06-28 김정우 무상입고 탭페이지 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtFcRecList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPtFcRecDetail') ,'10','Y','LABEL','ptNo'); 

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPgMngDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maPgMngFieldList') ,'30','Y','TAB','maPgMngFieldList'); 

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPgMngFieldList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPgMngFieldDetail') ,'10','Y','TAB','maPgMngFieldDetail'); 


/** 2016-06-29 노정현 월별보전목표 */
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL , (SELECT page_id FROM TAPAGE WHERE file_name='maMtGoalList'),(SELECT page_id FROM TAPAGE WHERE file_name='maMtGoalDetail') , '10', 'Y', 
    'LABEL', 'date');
/** 2016-06-30 김정우 라인가동계획  */
    INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL , (SELECT page_id FROM TAPAGE WHERE file_name='maLineRunPlanList'),(SELECT page_id FROM TAPAGE WHERE file_name='maLineRunPlanDetail') , '10', 'Y', 
    'LABEL', 'workDate');

INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL , (SELECT page_id FROM TAPAGE WHERE file_name='maLnGoalList'),(SELECT page_id FROM TAPAGE WHERE file_name='maLnGoalDetail') , '10', 'Y', 
    'LABEL', 'date');
    
INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL , (SELECT page_id FROM TAPAGE WHERE file_name='maPmMstrList'),(SELECT page_id FROM TAPAGE WHERE file_name='maPmTrMstrDetail') , '80', 'Y', 
    'LABEL', 'pmNo');

/** 2016-07-06 김정우 작업결과 교육, 교육자 탭 추가 */
    
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultTrEleMstrDetail') ,'120','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultTrEleMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultTrEleCraftList') ,'10','Y','TAB','maWoResultTrEleCraftList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultTrEleCraftList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultTrEleCraftDetail') ,'10','Y','LABEL','trainUser');
/** 2016-07-07 김정우 설비구성품 탭 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqMstrItemsList') ,'15','Y','TAB','maEqMstrItemsList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrItemsList') ,(select aa.page_id from tapage aa where aa.file_name = 'maEqMstrItemsDetail') ,'10','Y','LABEL','accessoryName');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoMonthWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultTrEleMstrDetail') ,'110','Y','LABEL','woNo');


INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtIssList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPtIssDetail') ,'110','Y','LABEL','partNo');
/** 2016-07-28 김정우 작업결과에 첨부문서 붙히기 */

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmInsMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'30','Y','TAB','maDocLibList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRprMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'20','Y','TAB','maDocLibList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRplMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'30','Y','TAB','maDocLibList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmClnMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'30','Y','TAB','maDocLibList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmOilMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'30','Y','TAB','maDocLibList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRprMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'20','Y','TAB','maDocLibList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRplMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'30','Y','TAB','maDocLibList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmOilMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'30','Y','TAB','maDocLibList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRprMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'20','Y','TAB','maDocLibList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRplMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'30','Y','TAB','maDocLibList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultTrEleMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'20','Y','TAB','maDocLibList');

/** 2016-07-27 김정우 월별재고목표 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maMonthStockGoalList') ,(select aa.page_id from tapage aa where aa.file_name = 'maMonthStockGoalDetail') ,'10','Y','LABEL','yyyymm');
/** 2016-08-03 김정우 월간보전지표 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maMonLocDnChart') ,(select aa.page_id from tapage aa where aa.file_name = 'maMonLocDnDetail') ,'10','Y','LABEL','yyyymm');
/** 2016-08-12 김정우 일일작업확인-작업목록  */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoDailyDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoDailyWoList') ,'20','Y','TAB','maWoDailyWoList');



INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPttMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPttMstrDetail') ,'10','Y','LABEL','partNo');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPttMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'30','Y','TAB','maDocLibList');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPttStckList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPttStckDetail') ,'10','Y','LABEL','partNo');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPttRecList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPttRecDetail') ,'10','Y','LABEL','partNo');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPttIssList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPttIssDetail') ,'10','Y','LABEL','ptIssListId');


/** 2016-09-06 박철완  */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPlantMngList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPlantMngDetail') ,'10','Y','LABEL','plant');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPttDisList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPttDisDetail') ,'10','Y','LABEL','ptDisuseListId');

INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPttDisDetail'),  (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPttDisPartsList'), '10', 'Y', 
    'LABEL', 'ptItem');
    
    
    INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPttDisPartsList'),  (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPttDisPartsDetail'), '10', 'Y', 
    'LABEL', 'ptNo');
    
    INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoSchedList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoSchedDetail') ,'10','Y','LABEL','pmNo');


/** 2016.09.09 노정현*/
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
 VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPgUsrFieldList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPgUsrFieldDetail') ,'10','Y','LABEL','maPgUsrFieldDetail');
/** 2016-09-12 김정우 주간작업일정 추가 */
 
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoWeekWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmInsMstrDetail') ,'10','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoWeekWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRprMstrDetail') ,'20','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoWeekWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRplMstrDetail') ,'30','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoWeekWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmClnMstrDetail') ,'40','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoWeekWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmOilMstrDetail') ,'50','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoWeekWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRprMstrDetail') ,'60','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoWeekWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRplMstrDetail') ,'70','Y','LABEL','woNo');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoWeekWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmOilMstrDetail') ,'80','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoWeekWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRprMstrDetail') ,'90','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoWeekWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRplMstrDetail') ,'100','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoWeekWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultTrEleMstrDetail') ,'110','Y','LABEL','woNo');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtPurReqDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'40','Y','TAB','maDocLibList'); 
 /** 2016-10-13 김정우 탭페이지    추가 */
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtPoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPtPoDetail') ,'10','Y','LABEL','poNo'); 

/** 2016-10-17 김정우 탭페이지    추가 */
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWkCtrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWkCtrDetail') ,'10','Y','LABEL','wkCtrNo'); 

/** 2016-10-24 노정현 탭페이지    추가 */
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtIssEmgList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPtIssEmgDetail') ,'10','Y','LABEL','ptIssListId'); 

/** 2016-10-24 김정우 탭페이지 추가 */
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maResList') ,(select aa.page_id from tapage aa where aa.file_name = 'maResDetail') ,'10','Y','LABEL','keyName'); 


/** 2016-10-28 김정우 금형관리 추가 */
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maMoldsList') ,(select aa.page_id from tapage aa where aa.file_name = 'maMoldsDetail') ,'10','Y','LABEL','moldsNo'); 

/** 2016-11-03 노정현 Help Desk 추가 */
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maHelpList') ,(select aa.page_id from tapage aa where aa.file_name = 'maHelpDetail') ,'10','Y','LABEL','reqNo'); 

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtBuyReqHdrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'20','Y','TAB','maDocLibList'); 


/*2016.11.08일 박철완..설비상세유형 세부적으로 분리..**/
insert into TAPGPAGE(pgpage_id,page_id,c_page_id,ord_no,is_use,key_type,key_no)
select sqapgpage_id.nextval,page_id
        ,(select page_id from tapage where file_name = 'maEqMachineMstrDetail')
        ,ord_no,is_use,key_type,key_no
from TAPGPAGE
where page_id  = (select page_id from tapage where file_name = 'maEqMstrList')
         and c_page_id =  (select page_id from tapage where file_name = 'maEqMstrDetail') ;

insert into TAPGPAGE(pgpage_id,page_id,c_page_id,ord_no,is_use,key_type,key_no)
select sqapgpage_id.nextval,page_id
        ,(select page_id from tapage where file_name = 'maEqMoldMstrDetail')
        ,ord_no,is_use,key_type,key_no
from TAPGPAGE
where page_id  = (select page_id from tapage where file_name = 'maEqMstrList')
         and c_page_id =  (select page_id from tapage where file_name = 'maEqMstrDetail') ;

insert into TAPGPAGE(pgpage_id,page_id,c_page_id,ord_no,is_use,key_type,key_no)
select sqapgpage_id.nextval,page_id
        ,(select page_id from tapage where file_name = 'maEqToolMstrDetail')
        ,ord_no,is_use,key_type,key_no
from TAPGPAGE
where page_id  = (select page_id from tapage where file_name = 'maEqMstrList')
         and c_page_id =  (select page_id from tapage where file_name = 'maEqMstrDetail') ;

insert into TAPGPAGE(pgpage_id,page_id,c_page_id,ord_no,is_use,key_type,key_no)
select sqapgpage_id.nextval,page_id
        ,(select page_id from tapage where file_name = 'maEqBuildingMstrDetail')
        ,ord_no,is_use,key_type,key_no
from TAPGPAGE
where page_id  = (select page_id from tapage where file_name = 'maEqMstrList')
         and c_page_id =  (select page_id from tapage where file_name = 'maEqMstrDetail') ;

insert into TAPGPAGE(pgpage_id,page_id,c_page_id,ord_no,is_use,key_type,key_no)
select sqapgpage_id.nextval,page_id
        ,(select page_id from tapage where file_name = 'maEqVehicleMstrDetail')
        ,ord_no,is_use,key_type,key_no
from TAPGPAGE
where page_id  = (select page_id from tapage where file_name = 'maEqMstrList')
         and c_page_id =  (select page_id from tapage where file_name = 'maEqMstrDetail') ;

insert into TAPGPAGE(pgpage_id,page_id,c_page_id,ord_no,is_use,key_type,key_no)
select sqapgpage_id.nextval,page_id
        ,(select page_id from tapage where file_name = 'maEqUtilityMstrDetail')
        ,ord_no,is_use,key_type,key_no
from TAPGPAGE
where page_id  = (select page_id from tapage where file_name = 'maEqMstrList')
         and c_page_id =  (select page_id from tapage where file_name = 'maEqMstrDetail') ;

insert into TAPGPAGE(pgpage_id,page_id,c_page_id,ord_no,is_use,key_type,key_no)
select sqapgpage_id.nextval,page_id
        ,(select page_id from tapage where file_name = 'maEqPartMstrDetail')
        ,ord_no,is_use,key_type,key_no
from TAPGPAGE
where page_id  = (select page_id from tapage where file_name = 'maEqMstrList')
         and c_page_id =  (select page_id from tapage where file_name = 'maEqMstrDetail') ;


         insert into TAPGPAGE(pgpage_id,page_id,c_page_id,ord_no,is_use,key_type,key_no)
select sqapgpage_id.nextval
        ,(select page_id from tapage where file_name = 'maEqMachineMstrDetail') as page_id
        ,c_page_id
        ,ord_no,is_use,key_type,key_no
from TAPGPAGE
where page_id  = (select page_id from tapage where file_name = 'maEqMstrDetail');

insert into TAPGPAGE(pgpage_id,page_id,c_page_id,ord_no,is_use,key_type,key_no)
select sqapgpage_id.nextval
        ,(select page_id from tapage where file_name = 'maEqMoldMstrDetail') as page_id
        ,c_page_id
        ,ord_no,is_use,key_type,key_no
from TAPGPAGE
where page_id  = (select page_id from tapage where file_name = 'maEqMstrDetail') ;

insert into TAPGPAGE(pgpage_id,page_id,c_page_id,ord_no,is_use,key_type,key_no)
select sqapgpage_id.nextval
        ,(select page_id from tapage where file_name = 'maEqToolMstrDetail') as page_id
        ,c_page_id
        ,ord_no,is_use,key_type,key_no
from TAPGPAGE
where page_id  = (select page_id from tapage where file_name = 'maEqMstrDetail') ;

insert into TAPGPAGE(pgpage_id,page_id,c_page_id,ord_no,is_use,key_type,key_no)
select sqapgpage_id.nextval
        ,(select page_id from tapage where file_name = 'maEqBuildingMstrDetail') as page_id
        ,c_page_id
        ,ord_no,is_use,key_type,key_no
from TAPGPAGE
where page_id  = (select page_id from tapage where file_name = 'maEqMstrDetail') ;

insert into TAPGPAGE(pgpage_id,page_id,c_page_id,ord_no,is_use,key_type,key_no)
select sqapgpage_id.nextval
        ,(select page_id from tapage where file_name = 'maEqVehicleMstrDetail') as page_id
        ,c_page_id
        ,ord_no,is_use,key_type,key_no
from TAPGPAGE
where page_id  = (select page_id from tapage where file_name = 'maEqMstrDetail') ;

insert into TAPGPAGE(pgpage_id,page_id,c_page_id,ord_no,is_use,key_type,key_no)
select sqapgpage_id.nextval
        ,(select page_id from tapage where file_name = 'maEqUtilityMstrDetail') as page_id
        ,c_page_id
        ,ord_no,is_use,key_type,key_no
from TAPGPAGE
where page_id  = (select page_id from tapage where file_name = 'maEqMstrDetail') ;

insert into TAPGPAGE(pgpage_id,page_id,c_page_id,ord_no,is_use,key_type,key_no)
select sqapgpage_id.nextval
        ,(select page_id from tapage where file_name = 'maEqPartMstrDetail') as page_id
        ,c_page_id
        ,ord_no,is_use,key_type,key_no
from TAPGPAGE
where page_id  = (select page_id from tapage where file_name = 'maEqMstrDetail') ;



/*2016.11.08 설비마스터 상세화면들에 권한주기..**/
/*         
insert into TAUGPGPGAU(ugpgpgau_id, usrgrp_id, pgpage_id)
select 
   sqaugpgpgau_id.nextval as ugpgpgau_id
  ,a.usrgrp_id               as usrgrp_id
  ,b.page_id                 as pgpage_id
from TAUSRGRP a
    , (select page_id from tapage where file_name in ('maEqMachineMstrDetail','maEqMoldMstrDetail','maEqToolMstrDetail','maEqBuildingMstrDetail','maEqVehicleMstrDetail','maEqUtilityMstrDetail','maEqPartMstrDetail')
     ) b
where a.usrgrp_no in ('ADMIN','MANAGER','SYSTEM','STAFF')
*/
         


/** 2016-11-16 노정현 개선진행현황 상세 텝 추가 */
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWrkImpList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWrkImpDetail') ,'10','Y','LABEL','goWrkImpNo'); 

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWrkImpDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'20','Y','TAB','maDocLibList'); 

/** 2016-12-20 김정우 추가 */

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmGmMstrDetail') ,'130','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoWeekWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmGmMstrDetail') ,'120','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoMonthWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmGmMstrDetail') ,'120','Y','LABEL','woNo');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmGmMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultCraftList') ,'10','Y','TAB','maWoResultCraftList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmGmMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'20','Y','TAB','maDocLibList');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPmGmMstrDetail') ,'90','Y','LABEL','pmNo');  

/** 2017-01-05 김정우 작업시간 설정 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maLineTimeList') ,(select aa.page_id from tapage aa where aa.file_name = 'maLineTimeDetail') ,'10','Y','LABEL','eqLocNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maLineTimeDowList') ,(select aa.page_id from tapage aa where aa.file_name = 'maLineTimeDowDetail') ,'10','Y','LABEL','day2');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maLineTimeDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maLineTimeDowList') ,'10','Y','TAB','maLineTimeDowList');

/** 2017-01-10 김정우 추가 */

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoDailyDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoDailyActList') ,'30','Y','LABEL','mainActivities');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoDailyActList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoDailyActDetail') ,'10','Y','LABEL','equipName');

-----------------------------------------------------------------------------
--------------------------------유한킴벌리 patch완료 2017.01.13일-------------------
-----------------------------------------------------------------------------

/** 2017-01-18 김정우 작업요청 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoReqList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoReqDetail') ,'10','Y','LABEL','woReqNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoReqDetail') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoReqResList') ,'10','Y','TAB','maWoReqResList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoReqResList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoReqResDetail') ,'10','Y','LABEL','date');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoReqDetail') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoReqDocLibList') ,'20','Y','TAB','maDocLibList');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoReqDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoReqDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoReqResDetail') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoReqResDocLibList') ,'10','Y','TAB','maDocLibList');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoReqResDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoReqResDocLibDetail') ,'10','Y','TAB','maDocLibDetail');

/**2017-01-25 김정우 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 
'maWoDayRptList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoDayRptDetail') 
,'10','Y','LABEL','date');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 
'maWoDayRptDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoDayRptWoList') 
,'10','Y','TAB','maWoDayRptWoList');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 
'maWoDayRptDetail') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoDayRptDocLibList') ,'20','Y','TAB','maDocLibList');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 
'maWoDayRptDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoDayRptDocLibDetail') ,'10','Y','TAB','maDocLibDetail');


/**2017-02-11 박철완 추가 */

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maPmCalMstrDetail') ,'90','Y','LABEL','pmNo');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmCalMstrDetail') ,'130','Y','LABEL','woNo');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmCalMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultCraftList') ,'10','Y','TAB','maWoResultCraftList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmCalMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'20','Y','TAB','maDocLibList');


/** 2017-02-21 김정우 추가 */

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmBaseMstrDetail') ,'140','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoWeekWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmBaseMstrDetail') ,'140','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoMonthWoList') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmBaseMstrDetail') ,'140','Y','LABEL','woNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmBaseMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRplCraftList') ,'10','Y','TAB','maWoResultCraftList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmBaseMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRplPartList') ,'20','Y','TAB','maWoResultPartList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmBaseMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'30','Y','TAB','maDocLibList');


/** 2017-03-09 노정현 추가  */


UPDATE  TAPGPAGE x SET  c_page_id = (SELECT page_id FROM TAPAGE WHERE file_name ='maWrkImpCnDocList')                                                 
WHERE  x.page_id  = (SELECT page_id FROM TAPAGE WHERE file_name ='maWrkImpDetail');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWrkImpCnDocList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWrkImpCnDocDetail') ,'30','Y','TAB','maDocLibList');
           
 -----------------------------------------------------------------------------
--------------------------------유한킴벌리 patch완료 2017.03.15일-------------------
-----------------------------------------------------------------------------

/** 2017-03-21 노정현 추가  */

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mcMenuList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mcMenuDetail') ,'10','Y','TAB','mcMenuDetail'); 

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mcUserList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mcUserDetail') ,'10','Y','TAB','mcUserDetail'); 


   

/**2017-03-24 김정우 추가 */

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPgMngDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPgMngGrdList') ,'40','Y','TAB','maPgMngGrdList'); 

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPgMngGrdList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPgMngGrdDetail') ,'10','Y','TAB','maGrdMngDetail'); 

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPgMngGrdDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPgMngGrdColList') ,'10','Y','TAB','maPgMngGrdList'); 

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPgMngGrdColList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPgMngGrdColDetail') ,'10','Y','LABEL','columnId'); 


/**2017-04-04 이규선 추가 */
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maTableList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maTableDetail') ,'10','Y','TAB','maTableDetail');


INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maTableDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'maTableColList') ,'10','Y','TAB','maTableColList');



-----------------------------------------------------------------------------
--------------------------------mseat patch완료 2017.04.04일-------------------
-----------------------------------------------------------------------------
-----------------------------------------------------------------------------
--------------------------------다이모스 체코 patch완료 2017.04.04일-------------------
-----------------------------------------------------------------------------
-----------------------------------------------------------------------------
--------------------------------다이모스 슬로박 patch완료 2017.04.04일-------------------
-----------------------------------------------------------------------------
-----------------------------------------------------------------------------
--------------------------------다이모스 몬테레이 patch완료 2017.04.04일-------------------
-----------------------------------------------------------------------------
-----------------------------------------------------------------------------
--------------------------------다이모스 slp patch완료 2017.04.04일-------------------
-----------------------------------------------------------------------------
-----------------------------------------------------------------------------
--------------------------------브라질 patch완료 2017.03.24일-------------------
-----------------------------------------------------------------------------
-----------------------------------------------------------------------------
--------------------------------다이모스 조지아 patch완료 2017.03.24일-------------------
-----------------------------------------------------------------------------

/**2017-04-07 이규선 추가 */
update TAPGPAGE
set key_type='LABEL',
key_no='table'
where page_id=(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maTableList') ;
 

update TAPGPAGE
set key_type='LABEL',
key_no='column'
where page_id=(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maTableDetail') ;


 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maTableColList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maTableColDetail') ,'10','Y','LABEL','column');
;


/** 2017-04-07 노정현 사용자데이터 조회 추가  */

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mcDataSelectList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mcDataSelectDetail') ,'10','Y','TAB','mcDataSelectDetail'); 

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mcDataSelectDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mcDataSelectScript') ,'10','Y','TAB','mcDataSelectScript'); 
;


/** 2017-04-07 노정현 사용자데이터 조회 추가  */

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mcDataSelectList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mcDataSelectDetail') ,'10','Y','TAB','mcDataSelectDetail'); 

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mcDataSelectDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mcDataSelectScript') ,'10','Y','TAB','mcDataSelectScript'); 



-----------------------------------------------------------------------------
--------------------------------유한킴벌리 patch완료 2017.04.12일-------------------
-----------------------------------------------------------------------------


/** 2017-05-17 노정현 사용자데이터 조회 추가  */

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptDetail') ,'10','Y','TAB','maUserRptDetail'); 

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptDesign') ,'10','Y','TAB','maUserRptDesign'); 

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptPopup') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptTableList') ,'10','Y','TAB','maUserRptTableList'); 

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptTableList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptTableDetail') ,'10','Y','TAB','maUserRptTableDetail'); 

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptTableDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptJoinList') ,'10','Y','TAB','maUserRptJoinList'); 

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptJoinList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptJoinDetail') ,'10','Y','TAB','maUserRptJoinDetail'); 

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptPopup') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptColList') ,'30','Y','TAB','maUserRptColList'); 

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptColList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptColDetail') ,'10','Y','TAB','maUserRptColDetail'); 

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptPopup') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptParamList') ,'40','Y','TAB','maUserRptParamList'); 

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptParamList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptParamDetail') ,'10','Y','TAB','maUserRptParamDetail'); 

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptPopup') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptOrdList') ,'50','Y','TAB','maUserRptOrdList'); 

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptOrdList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maUserRptOrdDetail') ,'10','Y','TAB','maUserRptOrdDetail'); 



INSERT INTO TAPGPAGE
   (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
 VALUES
   (SQAPGPAGE_ID.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='partAdjStkTakeList'),  (SELECT page_id FROM TAPAGE WHERE file_name='partAdjStkTakeDetail'), '10', 'Y', 'LABEL', 'reqNo');
   
   
   
   /** 2017-07-06  */
insert into tapgpage(pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no)
values(
    sqapgpage_id.nextval,  (select page_id from tapage where file_name = 'maEqMstrMoldList')
    , (select page_id from tapage where file_name = 'maEqMstrMoldDetail')
    ,'10','Y','LABEL','equipDesc'
);


insert into tapgpage( pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no )
values( sqapgpage_id.nextval
   ,  (select page_id from tapage where file_name = 'maEqMstrMoldProdList')
   ,  (select page_id from tapage where file_name = 'maEqMstrMoldProdDetail')
   , '10', 'Y', 'TAB', 'maEqMstrMoldProdList');

   
/*금형변경이력 목록페이지에 상세페이지 탭 연결*/
insert into tapgpage( pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no )
values( sqapgpage_id.nextval
   ,  (select page_id from tapage where file_name = 'maEqMstrMoldModHistList')
   ,  (select page_id from tapage where file_name = 'maEqMstrMoldModHistDetail')
   , '10', 'Y', 'TAB', 'maEqMstrMoldModHistList');

   
   /*금형상세에 생산품목,변경이력,첨부 탭 연결*/
insert into tapgpage( pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no )
values( sqapgpage_id.nextval
   ,  (select page_id from tapage where file_name = 'maEqMstrMoldDetail')
   ,  (select page_id from tapage where file_name = 'maEqMstrMoldProdList')
   , '10', 'Y', 'TAB', 'maEqMstrMoldProdList');

insert into tapgpage( pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no )
values( sqapgpage_id.nextval
   ,  (select page_id from tapage where file_name = 'maEqMstrMoldDetail')
   ,  (select page_id from tapage where file_name = 'maEqMstrMoldModHistList')
   , '20', 'Y', 'TAB', 'maEqMstrMoldModHistList');


insert into tapgpage( pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no )
values( sqapgpage_id.nextval
   ,  (select page_id from tapage where file_name = 'maEqMstrMoldDetail')
   ,  (select page_id from tapage where file_name = 'maDocLibList')
   , '30', 'Y', 'TAB', 'maDocLibList');

   
/** 2017-07-04 차한결 추가 */
 UPDATE tapgpage set is_use = 'N'
  WHERE page_id = (SELECT page_id FROM tapage WHERE file_name = 'maEqBuildingMstrDetail')
  AND c_page_id <> (SELECT page_id FROM tapage WHERE file_name = 'maDocLibList')
  ;


/** 2017-07-05 차한결 추가 */   
INSERT INTO tapgpage VALUES (SQAPGPAGE_ID.NEXTVAL, (SELECT page_id FROM tapage WHERE file_name = 'maEqToolMstrDetail'), (SELECT page_id FROM tapage WHERE file_name = 'assetListTcycleList'), '65','Y','TAB','assetListTcycleList');
  
/** 2017-07-07 차한결 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultPmCalMstrDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListCavalList') ,'5','Y','TAB','workListCavalList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListCavalList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListCavalDetail') ,'10','Y','TAB','workListCavalList'); 
/** 2017-07-11 김정우 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultCompTerminalList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultCompTerminalDetail') ,'10','Y','LABEL','terminalNo');

/** 2017-07-11 노정현 추가 */
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'failLibraryList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'failLibraryDetail') ,'10','Y','TAB','failLibraryDetail');
  
/** 2017-07-11 차한결 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPmMstrList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListRInsDetail') ,'10','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPmMstrList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListEInsDetail') ,'30','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPmMstrList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListDInsDetail') ,'20','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListRInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListEquipList') ,'10','Y','LABEL','equipment'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListRInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPmMstrPointList') ,'20','Y','LABEL','maPmMstrPointList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListDInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListEquipList') ,'10','Y','LABEL','equipment'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListDInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPmMstrPointList') ,'20','Y','LABEL','maPmMstrPointList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListEInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListEquipList') ,'10','Y','LABEL','equipment'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListEInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPmMstrPointList') ,'20','Y','LABEL','maPmMstrPointList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListEInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListSchdList') ,'30','Y','LABEL','date'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListSchdList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListSchdDetail') ,'10','Y','LABEL','date'); 
   


  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'orgEmpCertList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'orgEmpCertDetail') ,'10','Y','TAB','orgEmpCertDetail');
  
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEmpDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'orgEmpTrainList') ,'100','Y','TAB','orgEmpTrainList');
  
  
  /** 2017-07-12 노정현 추가 */

 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoReqResList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'reqWorkReswoDetail') ,'20','Y','LABEL','woNo');


update tapgpage set key_type ='TAB', key_no = 'simpleAction' where c_page_id = (select aa.page_id from tapage aa where aa.file_name = 'maWoReqResDetail');

update tapgpage set key_type ='TAB', key_no = 'issueWoAction' where c_page_id = (select aa.page_id from tapage aa where aa.file_name = 'reqWorkReswoDetail');
  /** 2017-07-14 이규선 추가 */
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'orgEmpTrainList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'orgEmpTrainDetail') ,'10','Y','LABEL','trainDesc');
where aa.file_name = 'reqWorkReswoDetail') ,'20','Y','LABEL','woNo');


update tapgpage set key_type ='TAB', key_no = 'simpleAction' where c_page_id = (select aa.page_id from tapage aa where aa.file_name = 'maWoReqResDetail');
update tapgpage set key_type ='TAB', key_no = 'issueWoAction' where c_page_id = (select aa.page_id from tapage aa where aa.file_name = 'reqWorkReswoDetail');



INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'certList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'certDetail') ,'10','Y','LABEL','certName');

update tapgpage set key_type ='TAB', key_no = 'issueWoAction' where c_page_id = (select aa.page_id from tapage aa where aa.file_name = 'reqWorkReswoDetail');


/** 2017-07-18 노정현 추가 */
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'docCtgList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'docCtgDetail') ,'10','Y','TAB','categCode');

/** 2017-07-19 이규선 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'eduDetail') ,'10','Y','LABEL','trainDesc');

/** 2017-07-20 노정현 추가 */

 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maEqDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maEqMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maPtDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maPtDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maPtMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMoldDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maEqMoldDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maEqMoldDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maEqMoldMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqToolDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maEqToolDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maEqToolDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maEqToolMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqBuildingDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maEqBuildingDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maEqBuildingDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maEqBuildingMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqVehicleDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maEqVehicleDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maEqVehicleDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maEqVehicleMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqUtilityDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maEqUtilityDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maEqUtilityDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maEqUtilityMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqPartDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maEqPartDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maEqPartDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maEqPartMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');


  /** 2017-07-21 차한결 추가  */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultCompWrkcalList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name ='consultCompWrkcalDetail') ,'10','Y','LABEL','workCal');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultCompWrkcalDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name ='consultCompWrkcalDowsetList') ,'10','Y','LABEL','wrkcalDowSet'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultCompWrkcalDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name ='consultCompWrkcalDaysetList') ,'20','Y','LABEL','wrkcalDaySet');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultCompWrkcalDowsetList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name ='consultCompWrkcalDowsetDetail') ,'10','Y','LABEL','wrkcalDowSet'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultCompWrkcalDaysetList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name ='consultCompWrkcalDaysetDetail') ,'10','Y','LABEL','wrkcalDaySet'); 


/** 2017-07-21 노정현 추가  */

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmCalDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoResultPmCalDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
  UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maWoResultPmCalDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maWoResultPmCalMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmGmDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoResultPmGmDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maWoResultPmGmDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maWoResultPmGmMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultTrEleDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoResultTrEleDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maWoResultTrEleDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maWoResultTrEleMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRplDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoResultCmRplDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maWoResultCmRplDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maWoResultCmRplMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRprDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoResultCmRprDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maWoResultCmRprDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maWoResultCmRprMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmOilDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoResultBmOilDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maWoResultBmOilDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maWoResultBmOilMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRplDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoResultBmRplDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maWoResultBmRplDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maWoResultBmRplMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRprDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoResultBmRprDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maWoResultBmRprDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maWoResultBmRprMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmOilDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoResultPmOilDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maWoResultPmOilDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maWoResultPmOilMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmClnDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoResultPmClnDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maWoResultPmClnDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maWoResultPmClnMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRplDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoResultPmRplDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maWoResultPmRplDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maWoResultPmRplMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRprDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoResultPmRprDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maWoResultPmRprDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maWoResultPmRprMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmInsDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoResultPmInsDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maWoResultPmInsDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maWoResultPmInsMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWoDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maWoDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maWoResultMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmFfailList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmFfailDetail') ,'10','Y','LABEL','funcNo');


INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmFfailDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name ='rcmFfailItemList') ,'10','Y','MENU','fnFail');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmFfailItemList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name ='rcmFfailItemDetail') ,'10','Y','LABEL','rcmFfailNo');


/** 2017-07-26 노정현 추가  */

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'partAdjStkTakeDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'partAdjStkTakeDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='partAdjStkTakeDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='partAdjStkTakeDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWrkImpDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maWrkImpDocLibDetail') ,'10','Y','TAB','maDocLibDetail');

 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maWrkImpDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maWrkImpDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPttMstrDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maPttMstrDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maPttMstrDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maPttMstrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtPurReqDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maPtPurReqDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maPtPurReqDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maPtPurReqDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtBuyReqHdrDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maPtBuyReqHdrDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maPtBuyReqHdrDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maPtBuyReqHdrDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maQnaAnsDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maQnaAnsDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maQnaAnsDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maQnaAnsDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maQnaDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maQnaDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maQnaDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maQnaDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maDocCntrCdDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maDocCntrCdDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maDocCntrCdDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocCntrCdDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtRepDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'maPtRepDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 
 UPDATE tapgpage SET c_page_id = (select a.page_id from TAPAGE a where a.file_name ='maPtRepDocLibList') 
where page_id =  (select a.page_id from TAPAGE a where a.file_name ='maPtRepDetail')  and c_page_id =  (select a.page_id from TAPAGE a where a.file_name ='maDocLibList');

/** 2017-07-26 노정현 추가  */

  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'docFileLov') ,'gridbox','첨부파일 팝업','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maPtRepDocLibList') ,'gridbox','부품수리 첨부문서 Grid','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maDocCntrCdDocLibList') ,'gridbox','일반자료실 첨부문서 Grid','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maQnaDocLibList') ,'gridbox','질의 첨부문서 Grid','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maQnaAnsDocLibList') ,'gridbox','질의변답 첨부문서 Grid','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maPtBuyReqHdrDocLibList') ,'gridbox','구매신청 첨부문서 Grid','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maPtPurReqDocLibList') ,'gridbox','부품수리 첨부문서 Grid','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maPttMstrDocLibList') ,'gridbox','공구 첨부문서 Grid','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWrkImpDocLibList') ,'gridbox','개선 첨부문서 Grid','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'partAdjStkTakeDocLibList') ,'gridbox','부품실사 첨부문서 Grid','10');


   INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmFfailDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmFfailDocLibList') ,'10','Y','TAB','maDocLibList');


   INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmFfailDocLibList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmFfailDocLibDetail') ,'10','Y','TAB','maDocLibDetail');

/** 2017-07-28 이규선 추가  */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmFuncEqList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmFuncEqDetail') ,'10','Y','LABEL','failNo');

 /** 2017-07-29 박철완 추가 */

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'certDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name ='certEmpList') ,'10','Y','LABEL','certEmp');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'certEmpList') ,(SELECT aa.page_id FROM tapage aa
WHERE aa.file_name = 'certEmpDetail') ,'10','Y','LABEL','certEmp');


INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name ='eduEmpList') ,'10','Y','LABEL','eduEmp');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduEmpList') ,(SELECT aa.page_id FROM tapage aa
WHERE aa.file_name = 'eduEmpDetail') ,'10','Y','LABEL','eduEmp');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmFuncEqDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmFuncEqItemList') ,'10','Y','MENU','failEq');


 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmFuncEqItemList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmFuncEqItemDetail') ,'10','Y','LABEL','asmb');

/** 2017-08-01 노정현 추가 */

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmFmeaList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmFmeaDetail') ,'10','Y','LABEL','failName');


/** 2017-08-02 노정현 추가  */

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmFmeaCrityList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmFmeaCrityDetail') ,'10','Y','LABEL','prompt');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmFmeaDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmFmeaCrityList') ,'10','Y','LABEL','critical');

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'rcmFmeaDetail') ,(select aa.page_id from tapage aa 
where aa.file_name = 'rcmFmeaDocLibList') ,'20','Y','TAB','maDocLibList');

  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'rcmFmeaDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'rcmFmeaDocLibDetail') ,'10','Y','TAB','maDocLibDetail');

 /** 2017-08-02 차한결 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPmRprMstrDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListRprEquipList') ,'10','Y','LABEL','equipment'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListRprEquipList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListRprEquipDetail') ,'10','Y','LABEL','equipment');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPmRplMstrDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListRplEquipList') ,'10','Y','LABEL','equipment'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListRplEquipList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListRplEquipDetail') ,'10','Y','LABEL','equipment');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPmGmMstrDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListGmEquipList') ,'10','Y','LABEL','equipment'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListGmEquipList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListGmEquipDetail') ,'10','Y','LABEL','equipment');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListRInsEquipList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListRInsEquipDetail') ,'10','Y','LABEL','equipment');
UPDATE tapgpage set c_page_id = (SELECT page_id FROM tapage WHERE file_name = 'workPmListRInsEquipList')
  WHERE page_id = ( SELECT page_id FROM tapage WHERE file_name = 'workPmListRInsDetail')
  AND c_page_id = ( SELECT page_id FROM tapage WHERE file_name = 'workPmListEquipList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListDInsEquipList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListDInsEquipDetail') ,'10','Y','LABEL','equipment');
UPDATE tapgpage set c_page_id = (SELECT page_id FROM tapage WHERE file_name = 'workPmListDInsEquipList')
 WHERE page_id = ( SELECT page_id FROM tapage WHERE file_name = 'workPmListDInsDetail')
  AND c_page_id = ( SELECT page_id FROM tapage WHERE file_name = 'workPmListEquipList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListEInsEquipList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListEInsEquipDetail') ,'10','Y','LABEL','equipment');  
UPDATE tapgpage set c_page_id = (SELECT page_id FROM tapage WHERE file_name = 'workPmListEInsEquipList')
 WHERE page_id = ( SELECT page_id FROM tapage WHERE file_name = 'workPmListEInsDetail')
  AND c_page_id = ( SELECT page_id FROM tapage WHERE file_name = 'workPmListEquipList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPmInsMstrDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListInsEquipList') ,'10','Y','LABEL','equipment'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListInsEquipList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListInsEquipDetail') ,'10','Y','LABEL','equipment');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPmCalMstrDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListCalEquipList') ,'10','Y','LABEL','equipment'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListCalEquipList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListCalEquipDetail') ,'10','Y','LABEL','equipment'); 



/** 2017-08-02 이규선 추가 */
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmTaskMapList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmTaskMapDetail') ,'10','Y','LABEL','taskNo');


 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmTaskMapDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name ='rcmTaskMapItemList') ,'10','Y','LABEL','taskDesc');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmTaskMapItemList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name ='rcmTaskMapItemDetail') ,'10','Y','LABEL','taskDesc');

/** 2017-08-03 노정현 추가  */


 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmPmtaskList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmPmtaskDetail') ,'10','Y','LABEL','failName');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmPmtaskMapList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmPmtaskMapDetail') ,'10','Y','LABEL','prompt');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmPmtaskDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmPmtaskMapList') ,'10','Y','LABEL','pmtaskmap');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmPmtaskDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmPmtaskDocLibList') ,'20','Y','TAB','maDocLibList');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'rcmPmtaskDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'rcmPmtaskDocLibDetail') ,'10','Y','TAB','maDocLibDetail');

/** 2017-08-04 노정현 추가  */

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmPmtaskCndtList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmPmtaskCndtDetail') ,'10','Y','LABEL','altTask');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmPmtaskDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmPmtaskCndtList') ,'10','Y','TAB','pmtaskCndt');

 /** 2017-08-08 차한결 추가  */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysDetail') ,'10','Y','MENU','rcmSystem');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysFDefList') ,'10','Y','LABEL','funcDef'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysFDefList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysFDefDetail') ,'10','Y','LABEL','funcNo'); 
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
 VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysFDefDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysFEnvList') ,'10','Y','LABEL','funcEnv'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysFEnvList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysFEnvDetail') ,'10','Y','LABEL','prompt');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysEqList') ,'20','Y','LABEL','equipSet'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysEqList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysEqDetail') ,'10','Y','LABEL','equipment'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysEqDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysEqAsmbList') ,'10','Y','LABEL','eqAsmb'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysEqAsmbList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysEqAsmbDetail') ,'10','Y','LABEL','asmb');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysEmpList') ,'30','Y','LABEL','analyst'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysEmpList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysEmpDetail') ,'10','Y','LABEL','emp'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysDocLibList') ,'40','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmSysDocLibDetail') ,'10','Y','LABEL','docNo'); 

/** 2017-08-08 김정우 추가 */
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'consultPgmGuideList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'consultPgmGuideDetail') ,'10','Y','TAB','consultPgmGuideDetail');
/** 2017-08-08 김정우 추가 */
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmCrityList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmCrityDetail') ,'10','Y','TAB','rcmCrityDetail');

/**  2017-08-09 노정현 추가 */

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmPmtaskCrityList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmPmtaskCrityDetail') ,'10','Y','LABEL','prompt');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmPmtaskDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmPmtaskCrityList') ,'5','Y','LABEL','critical');


 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoWeekWoList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'maWoResultPmCalMstrDetail') ,'95','Y','LABEL','wo');


/** 2017-08-10 장효성 추가*/
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultCompDeptList') ,(SELECT aa.page_id FROM TAPAGE aa 
WHERE aa.file_name = 'consultCompDeptDetail') ,'10','Y','LABEL','dept');

/** 2017-08-10 김정우 추가 */
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmCrityDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmCrityColList') ,'10','Y','TAB','rcmCrityColList');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmCrityColList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmCrityColDetail') ,'10','Y','LABEL','prompt');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmCrityDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmCrityRowList') ,'20','Y','TAB','rcmCrityRowList');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmCrityRowList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmCrityRowDetail') ,'10','Y','LABEL','prompt');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmCrityDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmCrityValList') ,'30','Y','TAB','rcmCrityValList');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmCrityValList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'rcmCrityValDetail') ,'10','Y','LABEL','prompt');

/** 2017-08-18 이규선 추가 */
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'invtPrcTpList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'invtPrcTpDetail') ,'10','Y','LABEL','invtNo');

/** 2017-08-21 김영주 추가*/
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultCompUserList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultCompUserDetail') ,'10','Y','LABEL','userName1'); 

/** 2017-08-21 이규선 추가*/
   INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'invtPrcTpDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name ='invtPrcTpItemList') ,'10','Y','LABEL','proc');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'invtPrcTpItemList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name ='invtPrcTpItemDetail') ,'10','Y','LABEL','lType');


/** 2017-08-22 이근환 추가  */

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'consultCompEmpList') ,(select aa.page_id from tapage aa where aa.file_name = 'consultCompEmpDetail') ,'10','Y','LABEL','empNo'); 

/** 2017-08-22 노정현 추가  */
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'invtList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'invtDetail') ,'10','Y','TAB','invtlistNo');

/** 2017-08-23 김영주 추가*/
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assAssetList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assAssetDetail') ,'10','Y','LABEL','docCountrNo'); 


 /** 2017-08-23 김정우 추가 */
 
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'assBaseList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'assBaseDetail') ,'10','Y','LABEL','number');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'assBaseDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'assBaseGradeList') ,'10','Y','TAB','assBaseGradeList');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'assBaseGradeList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'assBaseGradeDetail') ,'10','Y','LABEL','grade0');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'assBaseDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'assBasePointList') ,'20','Y','TAB','assBasePointList');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'assBasePointList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'assBasePointDetail') ,'10','Y','LABEL','prompt');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'assBasePointDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'assBasePointValList') ,'10','Y','TAB','assBasePointValList');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'assBasePointValList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'assBasePointValDetail') ,'10','Y','LABEL','assBase');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'assBaseDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'assBaseDocLibList') ,'30','Y','TAB','maDocLibDetail');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'assBaseDocLibList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'assBaseDocLibDetail') ,'10','Y','TAB','maDocLibDetail');



/** 2017-08-24 박철완 작업요청 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqWorkList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'reqWorkDetail') ,'10','Y','LABEL','woReqNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqWorkDetail') ,(select aa.page_id from tapage aa 
where aa.file_name = 'reqWorkResList') ,'10','Y','TAB','reqWorkResList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqWorkResList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'reqWorkResDetail') ,'10','Y','LABEL','date');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqWorkDetail') ,(select aa.page_id from tapage aa 
where aa.file_name = 'reqWorkDocLibList') ,'20','Y','TAB','maDocLibList');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqWorkDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'reqWorkDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqWorkResDetail') ,(select aa.page_id from tapage aa 
where aa.file_name = 'reqWorkResDocLibList') ,'10','Y','TAB','maDocLibList');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqWorkResDocLibList') ,(select aa.page_id from tapage aa 
where aa.file_name = 'reqWorkResDocLibDetail') ,'10','Y','TAB','maDocLibDetail');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrDetail') ,(select aa.page_id from tapage aa where aa.file_name = 'assetListMstrToolsList') ,'50','Y','TAB','assetListMstrToolsList');



/** 2017-08-24 노정현 추가  */


 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'invtPhaseList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'invtPhaseDetail') ,'10','Y','TAB','invtlistNo');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'invtDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'invtPhaseList') ,'10','Y','TAB','maCdSysCodeDetail');


 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'invtDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'invtDocLibList') ,'20','Y','TAB','maDocLibList');


 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'invtDocLibList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'invtDocLibDetail') ,'20','Y','TAB','maDocLibDetail');


/** 2017-08-24  장효성 추가 */

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'invtPrcTpDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'invtPrcTpItemDocLibList') ,'40','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'invtPrcTpItemDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'invtPrcTpItemDocLibDetail') ,'10','Y','TAB','maDocLibDetail');

/** 2017-08-24 노정현 추가 */

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'invtPrcList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'invtPrcDetail') ,'10','Y','TAB','invtPrcDetail');

/** 2017-08-25 이근환 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrWorkflowList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrWorkflowDetail') ,'10','Y','LABEL','docCountrNo'); 

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrWorkflowDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrWorkflowPhaseList') ,'10','Y','TAB','mgrWorkflowPhaseList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrWorkflowPhaseList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrWorkflowPhaseDetail') ,'10','Y','TAB','mgrWorkflowPhaseList'); 



/** 2017-08-29 노정현 추가 */

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'invtPrcDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'invtPrcDocLibList') ,'20','Y','TAB','maDocLibList');


 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'invtPrcDocLibList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'invtPrcDocLibDetail') ,'20','Y','TAB','maDocLibDetail');


/** 2017-08-30 김영주 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assAssetDetail') ,(SELECT aa.page_id FROM TAPAGE aa 
WHERE aa.file_name = 'assAssetScoreList') ,'10','Y','TAB','assAssetScoreList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assAssetScoreList') ,(SELECT aa.page_id FROM TAPAGE aa 
WHERE aa.file_name = 'assAssetScoreDetail') ,'10','Y','LABEL','prompt');

/** 2017-08-30 노정현 추가 */

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultMstrList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'maWoResultPmGnlMstrDetail') ,'140','Y','LABEL','woNo');


 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workListGnlCaEqList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'workListGnlCaEqDetail') ,'10','Y','LABEL','calibEq');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPmGnlMstrDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'workListGnlCaEqList') ,'10','Y','LABEL','calibEq');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workListGnlCavalList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'workListGnlCavalDetail') ,'10','Y','LABEL','calibPointType');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPmGnlMstrDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'workListGnlCavalList') ,'20','Y','TAB','workListCavalList');


 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultGnlCaCraftList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'maWoResultGnlCaCraftDetail') ,'10','Y','LABEL','woCraft');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPmGnlMstrDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'maWoResultGnlCaCraftList') ,'30','Y','LABEL','woCraft');


 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultGnlCaDocLibList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'maWoResultGnlCaDocLibDetail') ,'10','Y','TAB','maDocLibDetail');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPmGnlMstrDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'maWoResultGnlCaDocLibList') ,'40','Y','TAB','maDocLibList');

/** 2017-09-08 차한결 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiDetail') ,'10','Y','MENU','maPmInsList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiDocLibList') ,'20','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiDocLibDetail') ,'10','Y','LABEL',''); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPointList') ,'10','Y','TAB','maPmMstrPointList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPointList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPointDetail') ,'10','Y','LABEL','checkPoint');

 /** 2017-09-14 이근환 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPmMstrList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListPtrlDetail') ,'10','Y','LABEL','ptrlNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListPtrlDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListPtrlRtList') ,'10','Y','TAB','ptrlRt'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListPtrlRtList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListPtrlRtDetail') ,'10','Y','LABEL','ptrlOrd'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListPtrlRtDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListPtrlRtPointList') ,'10','Y','TAB','maPmMstrPointList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListPtrlRtPointList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListPtrlRtPointDetail') ,'10','Y','LABEL','pmStepNum'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListPtrlDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListPtrlShiftList') ,'20','Y','LABEL','shiftType'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListPtrlShiftList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListPtrlShiftDetail') ,'10','Y','LABEL','shiftType'); 

/** 2017-09-19 장효성 추가*/
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from TAPAGE aa where aa.file_name = 'maEqMachMstrList') ,(select aa.page_id from TAPAGE aa where aa.file_name = 'maEqMstrDetail') ,'10','Y','LABEL','equipment');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from TAPAGE aa where aa.file_name = 'maEqUtilityMstrList') ,(select aa.page_id from TAPAGE aa where aa.file_name = 'maEqUtilityMstrDetail') ,'10','Y','LABEL','equipment');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from TAPAGE aa where aa.file_name = 'maEqToolMstrList') ,(select aa.page_id from TAPAGE aa where aa.file_name = 'maEqToolMstrDetail') ,'10','Y','LABEL','equipment');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
values( sqapgpage_id.nextval , (select aa.page_id from TAPAGE aa where aa.file_name = 'maEqBuildingMstrList') ,(select aa.page_id from TAPAGE aa where aa.file_name = 'maEqBuildingMstrDetail') ,'10','Y','LABEL','equipment');


/** 2017-09-19 이근환 추가*/
UPDATE TAPGPAGE SET key_no='maEqToolMstrDetail.maEqMstrSpecList'
WHERE c_page_id=(SELECT page_id FROM TAPAGE WHERE file_name='maEqMstrSpecList')
AND page_id=(SELECT page_id FROM TAPAGE WHERE file_name='maEqToolMstrDetail')


 /** 2017-09-19 김정우 추가 */
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workPmStdCalibList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'workPmStdCalibDetail') ,'10','Y','LABEL','calibType');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workPmStdCalibDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'workPmStdCalibValList') ,'10','Y','TAB','workPmStdCalibValList');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workPmStdCalibValList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'workPmStdCalibValDetail') ,'10','Y','LABEL','calibPointType');

  /** 2017-09-20 차한결 추가 */
INSERT INTO tapgpage 
SELECT 
sqapgpage_id.NEXTVAL,
(SELECT page_id FROM tapage WHERE file_name = 'workPmListWorkList'),
x.c_page_id,
ROWNUM*10,
'Y',
x.key_type,
x.key_no,
remark
 FROM tapgpage x  
WHERE page_id = (SELECT page_id FROM tapage y WHERE y.page_id = x.page_id AND y.file_name = 'maPmMstrList')  
AND c_page_id IN (SELECT page_id FROM tapage y WHERE file_name IN ('maPmRprMstrDetail','maPmRplMstrDetail','maPmOilMstrDetail','maPmClnMstrDetail','maPmGmMstrDetail'))
;
INSERT INTO tapgpage 
SELECT 
sqapgpage_id.NEXTVAL,
(SELECT page_id FROM tapage WHERE file_name = 'workPmListInsList'),
x.c_page_id,
ROWNUM*10,
'Y',
x.key_type,
x.key_no,
remark
 FROM tapgpage x  
WHERE page_id = (SELECT page_id FROM tapage y WHERE y.page_id = x.page_id AND y.file_name = 'maPmMstrList')  
AND c_page_id IN (SELECT page_id FROM tapage y WHERE file_name IN ('maPmInsMstrDetail','workPmListRInsDetail','workPmListDInsDetail','workPmListEInsDetail'))
;
INSERT INTO tapgpage 
SELECT 
sqapgpage_id.NEXTVAL,
(SELECT page_id FROM tapage WHERE file_name = 'workPmListCalList'),
x.c_page_id,
ROWNUM*10,
'Y',
x.key_type,
x.key_no,
remark
 FROM tapgpage x  
WHERE page_id = (SELECT page_id FROM tapage y WHERE y.page_id = x.page_id AND y.file_name = 'maPmMstrList')
AND c_page_id IN (SELECT page_id FROM tapage y WHERE file_name IN ('maPmCalMstrDetail','maPmCalEtcMstrDetail'))
;
INSERT INTO tapgpage 
SELECT 
sqapgpage_id.NEXTVAL,
(SELECT page_id FROM tapage WHERE file_name = 'workPmListTrList'),
x.c_page_id,
ROWNUM*10,
'Y',
x.key_type,
x.key_no,
remark
 FROM tapgpage x  
WHERE page_id = (SELECT page_id FROM tapage y WHERE y.page_id = x.page_id AND y.file_name = 'maPmMstrList')
AND c_page_id IN (SELECT page_id FROM tapage y WHERE file_name IN ('maPmTrMstrDetail'))
;

/** 2017-09-21 김영주 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListPtrlResultMstrDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListPointList') ,'10','Y','LABEL','pmContents');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListPointList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListPointDetail') ,'10','Y','LABEL','pmContents');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListPtrlResultMstrDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListDocLibList') ,'20','Y','TAB','maDocLibList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListDocLibDetail') ,'20','Y','TAB','maDocLibDetail');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListPtrlResultList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListPtrlResultMstrDetail') ,'10','Y','LABEL','date'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workCalPmPtrlMonthList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListPtrlResultMstrDetail') ,'10','Y','LABEL','date'); 

/** 2017-09-21 김정우 */
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workFmeaList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'workFmeaDetail') ,'10','Y','LABEL','number');

/*2017.09.21 이근환*/
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'appReadyList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'invtPrcDetail') ,'20','Y','TAB','invtPrcDetail'); 

  /** 2017-09-22 차한결 추가 */
INSERT INTO tapgpage 
SELECT 
sqapgpage_id.NEXTVAL,
(SELECT page_id FROM tapage WHERE file_name = 'workListPmiList'),
x.c_page_id,
ROWNUM*10,
'Y',
x.key_type,
x.key_no,
remark
 FROM tapgpage x  
WHERE page_id = (SELECT page_id FROM tapage y WHERE y.page_id = x.page_id AND y.file_name = 'maWoResultMstrList')  
AND c_page_id IN (SELECT page_id FROM tapage y WHERE file_name IN ('maWoResultPmInsMstrDetail','workListRInsDetail','workListDInsDetail','workListEInsDetail'));

/**2017-09-22 장효성 추가*/ 
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultTrMstrList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultTrEleMstrDetail') ,'10','Y','LABEL','woNo');

/**2017-09-22 이근환 추가*/ 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'invtPrcDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maAppPrcList') ,'10','Y','LABEL','appByHist'); 

/**2017-09-25 이규선 추가*/ 
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoCmResultMstrList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultCmRprMstrDetail') ,'10','Y','LABEL','woNo');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoPmwResultMstrList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultPmRprMstrDetail') ,'10','Y','LABEL','woNo');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoPmwResultMstrList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultPmRplMstrDetail') ,'20','Y','LABEL','woNo');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoPmwResultMstrList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultPmOilMstrDetail') ,'20','Y','LABEL','woNo');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoPmwResultMstrList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultPmClnMstrDetail') ,'20','Y','LABEL','woNo');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoPmwResultMstrList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultPmGmMstrDetail') ,'20','Y','LABEL','woNo');

/** 2017-09-26 노정현 추가 */

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maEqPartMstrList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'maEqPartMstrDetail') ,'10','Y','LABEL','equipDesc');


/** 2017-09-26 김정우 추가 */
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultMstrList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'maWoResultPmSclMstrDetail') ,'140','Y','LABEL','woNo');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workListSclCaEqList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'workListSclCaEqDetail') ,'10','Y','LABEL','calibEq');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPmSclMstrDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'workListSclCaEqList') ,'10','Y','LABEL','calibEq');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPmSclMstrDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'workListSclCavalList') ,'20','Y','TAB','workListCavalList');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultSclCaCraftList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'maWoResultSclCaCraftDetail') ,'10','Y','LABEL','woCraft');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPmSclMstrDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'maWoResultSclCaCraftList') ,'30','Y','LABEL','woCraft');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultSclCaDocLibList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'maWoResultSclCaDocLibDetail') ,'10','Y','TAB','maDocLibDetail');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPmSclMstrDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'maWoResultSclCaDocLibList') ,'40','Y','TAB','maDocLibList');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultMstrList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'maWoResultPmPrsMstrDetail') ,'140','Y','LABEL','woNo');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workListPrsCaEqList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'workListPrsCaEqDetail') ,'10','Y','LABEL','calibEq');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPmPrsMstrDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'workListPrsCaEqList') ,'10','Y','LABEL','calibEq');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workListPrsCavalList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'workListPrsCavalDetail') ,'10','Y','LABEL','calibPointType');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPmPrsMstrDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'workListPrsCavalList') ,'20','Y','TAB','workListCavalList');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPrsCaCraftList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'maWoResultPrsCaCraftDetail') ,'10','Y','LABEL','woCraft');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPmPrsMstrDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'maWoResultPrsCaCraftList') ,'30','Y','LABEL','woCraft');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPrsCaDocLibList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'maWoResultPrsCaDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPmPrsMstrDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'maWoResultPrsCaDocLibList') ,'40','Y','TAB','maDocLibList');

/** 2017-09-28 김영주 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workFmeaReqList') ,(SELECT aa.page_id FROM TAPAGE aa 
WHERE aa.file_name = 'workFmeaReqDetail') ,'10','Y','LABEL','number');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workFmeaResList') ,(SELECT aa.page_id FROM TAPAGE aa 
WHERE aa.file_name = 'workFmeaResDetail') ,'10','Y','LABEL','number');


/** 2017-10-10 이규선 추가 */    
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPtRecDetail') ,(SELECT aa.page_id FROM TAPAGE aa 
WHERE aa.file_name = 'maPtRecSerialList') ,'10','Y','LABEL','Serial');


/** 2017-10-11 이규선 추가 */  
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPtRecSerialList') ,(SELECT aa.page_id FROM TAPAGE aa 
WHERE aa.file_name = 'maPtRecSerialDetail') ,'10','Y','LABEL','Serial');

/** 2017-10-11 이근환 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'daewoongKpiOeeDailyList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'daewoongKpiOeeDailyDetailList') ,'10','Y','',''); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'daewoongKpiOeeDailyList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'daewoongKpiOeeDailyChart') ,'20','Y','',''); 

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'daewoongKpiOeeMonthlyList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'daewoongKpiOeeMonthlyDetailList') ,'10','Y','',''); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'daewoongKpiOeeMonthlyList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'daewoongKpiOeeMonthlyChart') ,'20','Y','',''); 


/**2017-10-13 김정우 */
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduEmpDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'eduEmpDocLibList') ,'10','Y','TAB','maDocLibList');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduEmpDocLibList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'eduEmpDocLibDetail') ,'10','Y','TAB','maDocLibDetail');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'certEmpDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'certEmpDocLibList') ,'10','Y','TAB','maDocLibList');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'certEmpDocLibList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'certEmpDocLibDetail') ,'10','Y','TAB','maDocLibDetail');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'orgEmpTrainDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'orgEmpTrainDocLibList') ,'10','Y','TAB','maDocLibList');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'orgEmpTrainDocLibList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'orgEmpTrainDocLibDetail') ,'10','Y','TAB','maDocLibDetail');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'orgEmpCertDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'orgEmpCertDocLibList') ,'10','Y','TAB','maDocLibList');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'orgEmpCertDocLibList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'orgEmpCertDocLibDetail') ,'10','Y','TAB','maDocLibDetail');


/** 2017-10-16 김영주 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmCheckList') ,(SELECT aa.page_id FROM TAPAGE aa 
WHERE aa.file_name = 'workPmCheckDetail') ,'10','Y','LABEL','process'); 

/** 2017-10-16 장효성 추가*/
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPtStckDetail') ,(SELECT aa.page_id FROM TAPAGE aa 
WHERE aa.file_name = 'partStkSerialList') ,'120','Y','LABEL','partNo');

/**  2017-10-16 이근환 추가*/
UPDATE TAPGPAGE SET key_type='LABEL', key_no='daily' WHERE page_id=(SELECT page_id FROM TAPAGE WHERE file_name='daewoongKpiOeeDailyList');
UPDATE TAPGPAGE SET key_type='LABEL', key_no='monthly' WHERE page_id=(SELECT page_id FROM TAPAGE WHERE file_name='daewoongKpiOeeMonthlyList');

/**  2017-10-17 이근환 추가*/
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetReportLccEquipList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetReportLccEquipDetailList') ,'10','Y','LABEL','monthly'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetReportLccEquipList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetReportLccEquipChart') ,'20','Y','LABEL','monthly'); 

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetReportLccLocList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetReportLccLocDetailList') ,'10','Y','LABEL','monthly'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetReportLccLocList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetReportLccLocChart') ,'20','Y','LABEL','monthly'); 

/** 2017-10-18 차한결 추가 */
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
 VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'commRevHistList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'commRevHistDetail') ,'10','Y','TAB','REVISIONHISTORY');
 
  /** 2017-10-18 노정현 추가  */
 
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPmRplPartDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'workListPmRplPartSerialList') ,'10','Y','TAB','SerialNo');


 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workListPmRplPartSerialList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'workListPmRplPartSerialDetail') ,'10','Y','TAB','inSerialNo');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultCmRplPartDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'workListCmRplPartSerialList') ,'10','Y','TAB','SerialNo');


 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workListCmRplPartSerialList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'workListCmRplPartSerialDetail') ,'10','Y','TAB','inSerialNo');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultBmRplPartDetail') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'workListBmRplPartSerialList') ,'10','Y','TAB','SerialNo');


 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workListBmRplPartSerialList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'workListBmRplPartSerialDetail') ,'10','Y','TAB','inSerialNo');


/** 2017-10-19 장효성 추가  */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPtIssDetail') ,(SELECT aa.page_id FROM TAPAGE aa 
WHERE aa.file_name = 'partIssWoItemList') ,'120','Y','LABEL','serialNo');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'partIssWoItemList') ,(SELECT aa.page_id FROM TAPAGE aa 
WHERE aa.file_name = 'partIssWoItemDetail') ,'130','Y','LABEL','partNo');


/** 2017-10-19 김정우 */
    INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workCalPmRInsPeriodList') ,(SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workCalPmRInsPeriodDetail') ,'10','Y','LABEL','pmNo');


/** 2017-10-24 김영주 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListDInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa 
WHERE aa.file_name = 'workPmListDInsPointList') ,'20','Y','LABEL','pm');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListDInsPointList') ,(SELECT aa.page_id FROM TAPAGE aa 
WHERE aa.file_name = 'workPmListDInsPointDetail') ,'10','Y','LABEL','pm');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiDInsList') ,(SELECT aa.page_id FROM TAPAGE aa 
WHERE aa.file_name = 'workPmiDInsDetail') ,'10','Y','LABEL','woNo'); 

/** 2017-10-24 김정우 */
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoPmcResultMstrList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'maWoResultPmSclMstrDetail') ,'140','Y','LABEL','woNo');

 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoPmcResultMstrList') ,(SELECT aa.page_id FROM tapage aa 
WHERE aa.file_name = 'maWoResultPmPrsMstrDetail') ,'140','Y','LABEL','woNo');

/** 2017-10-24 장효성 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdDetail') ,'10','Y','LABEL','bdlstNo'); 

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdDocList') ,'40','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdDocList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdDocDetail') ,'10','Y','TAB','maDocLibDetail');

/** 2017-10-25 김영주 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiDInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiDInsPointList') ,'20','Y','LABEL','pm');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiDInsPointList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiDInsPointDetail') ,'10','Y','LABEL','pm');

/** 2017-10-25 김정우 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListPtrlDetail') ,'60','Y','LABEL','pmNo');

/** 2017-10-30 이규선 */
   INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workFinsList') ,(SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workCalPmRInsPeriodDetail') ,'10','Y','LABEL','pmNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStdPointHdrDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStdDocLibList') ,'40','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStdDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStdDocLibDetail') ,'10','Y','TAB','maDocLibDetail');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workFinsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workFinsEquipList') ,'20','Y','LABEL','equipLst'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workFinsEquipList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workFinsEquipDetail') ,'10','Y','LABEL','equipName');



INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workFinsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maFinsDocLibList') ,'40','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maFinsDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maFinsDocLibDetail') ,'10','Y','TAB','maDocLibDetail');


/** 2017-11-6 장효성 추가  */
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqMstrList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqFreqDetail') ,'20','Y','LABEL','equipDesc');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqFreqDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqMstrSpecList') ,'10','Y','TAB','maEqMstrSpecList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqFreqDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqMstrItemsList') ,'20','Y','TAB','maEqMstrItemsList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqFreqDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqMstrPartList') ,'30','Y','TAB','maEqMstrPartList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqFreqDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqMstrAsmbList') ,'40','Y','TAB','maEqMstrAsmbList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqFreqDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqMstrAssetList') ,'50','Y','TAB','maEqMstrAssetList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqFreqDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqFreqDocList') ,'60','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqFreqDocList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqFreqDocDetail') ,'10','Y','TAB','maDocLibDetail');



/** 2017-11-8 장효성 추가  */
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqMstrList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqBlockDetail') ,'20','Y','LABEL','equipDesc');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqBlockDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqMstrSpecList') ,'10','Y','TAB','maEqMstrSpecList');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqBlockDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqBlockDocList') ,'60','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqBlockDocList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqBlockDocDetail') ,'10','Y','TAB','maDocLibDetail');


/** 2017-11-10 이규선 추가  */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workFinsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workFinsExList') ,'25','Y','LABEL','examBy'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workFinsExList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workFinsExDetail') ,'10','Y','LABEL','name');




/** 2017-11-10 장효성 KAC 추가  */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdSafetyList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdSafetyDetail') ,'10','Y','LABEL','title'); 

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdSafetyDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdSafetyUsrList') ,'20','Y','LABEL','safeConsltUsr'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdSafetyUsrList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdSafetyUsrDetail') ,'10','Y','LABEL','name');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdSafetyDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdSafetyDocList') ,'60','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdSafetyDocList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdSafetyDocDetail') ,'10','Y','TAB','maDocLibDetail');


/** 2017-11-14 이규선 KAC 추가  */
   INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workMnginsList') ,(SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workMnginsDetail') ,'10','Y','LABEL','mngDesc');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMnginsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMnginsEquipList') ,'20','Y','LABEL','equipLst'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMnginsEquipList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMnginsEquipDetail') ,'10','Y','LABEL','equipName');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMnginsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maMnginsDocLibList') ,'60','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maMnginsDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maMnginsDocLibDetail') ,'10','Y','TAB','maDocLibDetail');


/** 2017-11-16 장효성 KAC 추가  */

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseDetail') ,'10','Y','LABEL','trainDesc'); 

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseContList') ,'10','Y','LABEL','course'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseContList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseContDetail') ,'10','Y','LABEL','courseDesc'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseChildList') ,'20','Y','LABEL','cEduCrsLst'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseChildList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseChildDetail') ,'10','Y','LABEL','trainDesc'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseCertiList') ,'30','Y','LABEL','certifi'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseCertiList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseCertiDetail') ,'10','Y','LABEL','certifiDesc'); 

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseEqList') ,'40','Y','LABEL','tgEqCtg'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseEqList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseEqDetail') ,'10','Y','LABEL','eqCtg2'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseManualList') ,'50','Y','LABEL','manual'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseManualList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseManualDetail') ,'10','Y','LABEL','title'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseManualDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseManualDocList') ,'60','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseManualDocList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseManualDocDetail') ,'10','Y','TAB','maDocLibDetail');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'appReadyList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseManualDetail') ,'30','Y','LABEL','appByHist');

  /** 2017-11-17 차한결 추가 KAC*/
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmPmtaskDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmPmtaskPointList') ,'17','Y','TAB','PMTASKPOINT'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmPmtaskPointList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmPmtaskPointDetail') ,'10','Y','TAB',''); 

/** 2017-11-21 차한결 KAC 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetAirportList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetAirportDetail') ,'10','Y','MENU','ASSETAIRPORT');


/** 2017-11-23 장효성 KAC 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngProfList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngProfDetail') ,'10','Y','LABEL','name');

/** 2017-11-24 이규선 KAC 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanHdrList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanHdrDetail') ,'10','Y','LABEL','year');


INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanHdrDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanCrsList') ,'40','Y','MENU','EDUDATE'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanCrsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanCrsDetail') ,'10','Y','MENU','TREDULIST'); 


/** 2017-11-24 장효성 KAC 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngDeptList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngDeptDetail') ,'10','Y','LABEL','eduDeptNo');


/** 2017-11-27 이규선 KAC 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanHdrDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanDocList') ,'60','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanDocList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanDocDetail') ,'10','Y','TAB','maDocLibDetail');

/** 2017-11-27 차한결 KAC 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduHistList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduHistDetail') ,'10','Y','LABEL','name'); 

/** 2017-11-27 장효성 KAC 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngTchList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngTchDetail') ,'10','Y','LABEL','trainDesc');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngTchDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngTchInfoList') ,'10','Y','LABEL','eduTch');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngTchInfoList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngTchInfoDetail') ,'10','Y','LABEL','name');


/** 2017-11-28 차한결 KAC 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduHistDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduHistUsrworkList') ,'10','Y','LABEL','wrkHist'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.nextval , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduHistUsrworkList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduHistUsrworkDetail') ,'10','Y','LABEL','dept');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduHistDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduHistUsrplanList') ,'20','Y','LABEL','study'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduHistUsrplanList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduHistUsrplanDetail') ,'10','Y','LABEL','trainDesc');
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
 VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduHistDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduHistUsrcertList') ,'30','Y','LABEL','cert'); 
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
 VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduHistUsrcertList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduHistUsrcertDetail') ,'10','Y','LABEL','certifi');
 
 /** 2017-11-29 차한결 KAC 추가 */
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
 VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduHistUsrcertDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduHistUsrcertHistList') ,'10','Y','LABEL','issueHist');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduHistDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduHistDocLibList') ,'40','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduHistDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduHistDocLibDetail') ,'10','Y','LABEL','docNo');



 /** 2017-11-29 장효성 KAC 추가 */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanBasicList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanBasicDetail') ,'10','Y','MENU','TREDULIST'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanBasicDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanBasicDocList') ,'60','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanBasicDocList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanBasicDocDetail') ,'10','Y','TAB','maDocLibDetail');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanRoutineList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanRoutineDetail') ,'10','Y','MENU','ROUTINEEDUTR'); 

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanRoutineDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanRoutineDocList') ,'60','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanRoutineDocList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanRoutineDocDetail') ,'10','Y','TAB','maDocLibDetail');



 /** 2017-12-01 장효성 KAC 추가 */

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrevalJobList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrevalJobDetail') ,'10','Y','LABEL','crsDesc'); 

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrevalJobDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrevalJobPracList') ,'10','Y','LABEL','eduPrac'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrevalJobPracList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrevalJobPracDetail') ,'10','Y','LABEL','stepNum');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrevalJobDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrevalJobDocList') ,'60','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrevalJobDocList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrevalJobDocDetail') ,'10','Y','TAB','maDocLibDetail'); 

  /** 2017-12-01 차한결KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanJobList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanJobDetail') ,'10','Y','LABEL','trainDesc'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanJobDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanJobSchedList') ,'10','Y','LABEL','eduTrainPlan'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanJobSchedList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanJobSchedDetail') ,'10','Y','LABEL','planDesc'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanJobDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanJobSchedPlanList') ,'20','Y','LABEL','course'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanJobSchedPlanList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanJobSchedPlanDetail') ,'10','Y','LABEL','eduTrainDesc'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanJobDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanJobDocLibList') ,'30','Y','LABEL','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanJobDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanJobDocLibDetail') ,'10','Y','LABEL','docNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmPmtaskDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmPmtaskCdList') ,'3','Y','LABEL','failCdSet'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmPmtaskCdList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmPmtaskCdDetail') ,'10','Y','LABEL','mofailDesc');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmFmeaDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmFmeaCdList') ,'5','Y','LABEL','failCdSet'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmFmeaCdList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmFmeaCdDetail') ,'10','Y','LABEL','mofailDesc');

 /**  2017-12-08 차한결 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptPmList') ,'15','Y','TAB','PMLIST');

/**  2017-12-12 차한결 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertDetail') ,'10','Y','LABEL','certifi');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertHistList') ,'10','Y','LABEL','certifiHist'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertHistList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertHistDetail') ,'10','Y','LABEL','certType');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertDocLibList') ,'20','Y','TAB','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertDocLibDetail') ,'10','Y','LABEL','docNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertIssue') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertIssueDocLibList') ,'10','Y','LABEL','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertIssueDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertIssueDocLibDetail') ,'10','Y','LABEL','docNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertStop') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertStopDocLibList') ,'10','Y','LABEL','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertStopDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertStopDocLibDetail') ,'10','Y','LABEL','docNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertCancel') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertCancelDocLibList') ,'10','Y','LABEL','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertCancelDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCertCancelDocLibDetail') ,'10','Y','LABEL','docNo');

/**  2017-12-15 차한결 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrPttList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrPttDetail') ,'10','Y','LABEL','tableDesc'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrPttDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrPttSubList') ,'10','Y','LABEL','pttTable'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrPttSubList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mgrPttSubDetail') ,'10','Y','LABEL','name');

  /** 2018-01-03 차한결KAC*/
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maUsrGrpDetail') ,(SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maUsrGrpAndroidAuthList') ,'20','Y','TAB','maUsrGrpAndroidAuthList');

/** 2018-01-05 장효성KAC*/

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetAirportDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetAirportRwyList') ,'030','Y','TAB','assetAirportRwyList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetAirportRwyList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetAirportRwyDetail') ,'10','Y','LABEL','rwy');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetAirportDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetAirportSerList') ,'010','Y','TAB','assetAirportSerList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetAirportSerList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetAirportSerDetail') ,'10','Y','LABEL','serviceDesign');


INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetAirportDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetAirportSafetyList') ,'020','Y','TAB','assetAirportSafetyList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetAirportSafetyList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetAirportSafetyDetail') ,'10','Y','LABEL','id'); 


/** 2018-01-12 노정현 KAC */


INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'invtDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'invtChargerList') ,'030','Y','TAB','charger'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'invtChargerList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'invtChargerDetail') ,'10','Y','LABEL','name');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO)
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'invtDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'invtSchedList') ,'040','Y','TAB','invtSchedule'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'invtSchedList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'invtSchedDetail') ,'10','Y','TAB','invtDesc');




/** 2018-01-17 장효성 KAC */


UPDATE  TAPGPAGE SET
  is_use='N'
  WHERE page_id= (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEmpDetail')
  AND key_no='orgEmpCertList'
  UPDATE  TAPGPAGE SET
  is_use='N' 
  WHERE page_id= (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEmpDetail')
  AND key_no='orgEmpTrainList'

/** 2018-01-17 차한결 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListFInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListPtrlDetail') ,'40','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListFInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPmInsMstrDetail') ,'10','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListFInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListDInsDetail') ,'20','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListFInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListRInsDetail') ,'30','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListFInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListEInsDetail') ,'60','Y','LABEL','pmNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workCalPmFInsPeriodList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workCalPmFInsPeriodDetail') ,'10','Y','LABEL','pmNo');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiFInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiFInsDetail') ,'10','Y','LABEL','maPmFInsList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiFInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPointList') ,'10','Y','LABEL','maPmMstrPointList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiFInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiDocLibList') ,'20','Y','LABEL','maDocLibList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptFInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptFInsDetail') ,'10','Y','LABEL','date'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptFInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptWoList') ,'10','Y','TAB','maWoDayRptWoList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptFInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptPmList') ,'20','Y','TAB','PMLIST'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptFInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptDocLibList') ,'30','Y','TAB','maDocLibList');



/** 2018-01-17 장효성 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEmpDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'orgEmpWrkspcList') ,'010','Y','TAB','orgEmpWrkspcList');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'orgEmpWrkspcList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'orgEmpWrkspcDetail') ,'10','Y','TAB','orgEmpWrkspcList');
  
  
/** 2018-01-18 장효성 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'orgWrkgrpList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'orgWrkgrpDetail') ,'10','Y','MENU','WRKGRP');

/** 2018-01-23 김영완 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduUserPlanList') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduUserPlanDetail') ,'10','Y','LABEL','empName'); 

        
        /** 2018-01-24 장효성 KAC */
        
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaYFinsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaYFinsDetail') ,'010','Y','MENU','YQNA');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMFinsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMFinsDetail') ,'010','Y','MENU','MQNA');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaWFinsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaWFinsDetail') ,'010','Y','MENU','WQNA');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaYFinsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maQnaAnsList') ,'010','Y','LABEL', 'answerPoint');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMFinsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maQnaAnsList') ,'010','Y','LABEL', 'answerPoint');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaWFinsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maQnaAnsList') ,'010','Y','LABEL', 'answerPoint');

/** 2018-01-25 김영완 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduUserPlanDetail') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduUserPlanContList') ,'10','Y','LABEL','course'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduUserPlanContList') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduUserPlanContDetail') ,'10','Y','LABEL','course'); 

/** 2018-01-25 차한결 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiFInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiFRegInsDetail') ,'20','Y','LABEL','maPmFInsList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiFInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiFRstInsDetail') ,'30','Y','LABEL','maPmFInsList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiFRegInsDetail') ,'20','Y','LABEL','maPmFInsList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiFRstInsDetail') ,'30','Y','LABEL','maPmFInsList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiFRegInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPointList') ,'10','Y','LABEL','maPmMstrPointList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiFRegInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiDocLibList') ,'20','Y','LABEL','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiFRstInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPointList') ,'10','Y','LABEL','maPmMstrPointList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiFRstInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiDocLibList') ,'20','Y','LABEL','maDocLibList');

/** 2018-01-29 김영완 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduUserWorkList') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduUserWorkDetail') ,'10','Y','LABEL','empName'); 

/** 2018-01-30 김영완 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCertList') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCertDetail') ,'10','Y','LABEL','certifiDesc'); 

/** 2018-01-31 김영완 KAC */
UPDATE 
      TAPGPAGE
SET   is_use = 'N'
WHERE 1=1
AND   page_id IN (SELECT page_id FROM TAPAGE WHERE 1=1 AND file_name IN ('eduCourseCertiList', 'eduCourseContList'));

UPDATE 
      TAPGPAGE
SET   is_use = 'N'
WHERE 1=1
AND   page_id IN (SELECT page_id FROM TAPAGE WHERE 1=1 AND file_name = 'eduUserPlanContList');

UPDATE 
      TAPGPAGE
SET   is_use = 'N'
WHERE 1=1
AND   c_page_id IN (SELECT page_id FROM TAPAGE WHERE 1=1 AND file_name IN ('eduCourseCertiList', 'eduCourseContList'));

UPDATE 
      TAPGPAGE
SET   is_use = 'N'
WHERE 1=1
AND   c_page_id IN (SELECT page_id FROM TAPAGE WHERE 1=1 AND file_name = 'eduUserPlanContList');

UPDATE 
      TAPGPAGE
SET   is_use = 'N'
WHERE 1=1
AND   page_id IN (SELECT page_id FROM TAPAGE WHERE 1=1 AND file_name IN ('eduTrplanJobSchedPlanList', 'eduTrplanJobDocLibList'));

UPDATE 
      TAPGPAGE
SET   is_use = 'N'
WHERE 1=1
AND   c_page_id IN (SELECT page_id FROM TAPAGE WHERE 1=1 AND file_name IN ('eduTrplanJobSchedPlanList', 'eduTrplanJobDocLibList'));

/** 2018-02-01 김영완 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduUserWorkDetail') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduUserWorkDailyList') ,'10','Y','LABEL','workDaily'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduUserWorkDailyList') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduUserWorkDailyDetail') ,'10','Y','LABEL','workStartEndDate'); 

/** 2018-02-05 차한결 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListFuncInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListPtrlDetail') ,'40','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListFuncInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPmInsMstrDetail') ,'10','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListFuncInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListDInsDetail') ,'20','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListFuncInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListRInsDetail') ,'30','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListFuncInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListEInsDetail') ,'60','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workCalPmFuncInsPeriodList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workCalPmFuncInsPeriodDetail') ,'10','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiFuncInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiFuncInsDetail') ,'10','Y','LABEL','maPmFuncInsList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiFuncInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPointList') ,'10','Y','LABEL','maPmMstrPointList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiFuncInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiDocLibList') ,'20','Y','LABEL','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptFuncInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptFuncInsDetail') ,'10','Y','LABEL','date'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptFuncInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptWoList') ,'10','Y','TAB','maWoDayRptWoList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptFuncInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptPmList') ,'20','Y','TAB','PMLIST'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptFuncInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptDocLibList') ,'30','Y','TAB','maDocLibList');



/** 2018-02-06 장효성 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngDetail') ,'010','Y','MENU','MNGINSPLAN');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngFieldList') ,'010','Y','TAB','workMngFieldList');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngFieldList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngFieldDetail') ,'10','Y','LABEL','name');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngErList') ,'020','Y','TAB','workMngErList');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngErList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngErDetail') ,'10','Y','LABEL','title');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngBestList') ,'030','Y','TAB','workMngBestList');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngBestList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngBestDetail') ,'10','Y','LABEL','title');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngDocLibList') ,'050','Y','TAB','maDocLibList');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngFieldDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngFieldDocLibList') ,'010','Y','TAB','maDocLibList');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngFieldDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngFieldDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngErDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngErDocLibList') ,'010','Y','TAB','maDocLibList');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngErDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngErDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngBestDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngBestDocLibList') ,'010','Y','TAB','maDocLibList');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngBestDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngBestDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngFieldMng') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngFieldMngDetail') ,'010','Y','MENU','MNGFIELDMNG');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngFieldMngDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngPerList') ,'010','Y','TAB','workMngPerList');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngFieldDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngPerList') ,'005','Y','TAB','workMngPerList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngFieldMngDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngFieldMngDocLibList') ,'050','Y','TAB','maDocLibList');
  INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngFieldMngDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngFieldMngDocLibDetail') ,'10','Y','TAB','maDocLibDetail');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngErMng') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngErMngDetail') ,'010','Y','MENU','MNGERMNG');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngErMngDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngErDocLibList') ,'050','Y','TAB','maDocLibList');
  
  
  
  
/** 2018-02-12 장효성 KAC */
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPtStckDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'partStkRecList') ,'010','Y','TAB','recPart');
  
/** 2018-02-13 차한결 KAC */
  
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListRadioInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListPtrlDetail') ,'40','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListRadioInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPmInsMstrDetail') ,'10','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListRadioInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListDInsDetail') ,'20','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListRadioInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListRInsDetail') ,'30','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListRadioInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListEInsDetail') ,'60','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workCalPmRadioInsPeriodList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workCalPmRadioInsPeriodDetail') ,'10','Y','LABEL','pmNo'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiRadioInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiRadioInsDetail') ,'10','Y','LABEL','maPmRadioInsList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiRadioInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiPointList') ,'10','Y','LABEL','maPmMstrPointList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiRadioInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiDocLibList') ,'20','Y','LABEL','maDocLibList'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptRadioInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptRadioInsDetail') ,'10','Y','LABEL','date'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptRadioInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptPmList') ,'20','Y','TAB','PMLIST'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptRadioInsDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptDocLibList') ,'30','Y','TAB','maDocLibList');

/** 2018-02-19 김영완 KAC */
UPDATE 
      TAPGPAGE
SET   is_use = 'Y'
      ,page_id = (SELECT page_id FROM TAPAGE WHERE 1=1 AND file_name = 'eduTrplanJobSchedDetail')
WHERE 1=1
AND   c_page_id = (SELECT page_id FROM TAPAGE WHERE 1=1 AND file_name = 'eduTrplanJobSchedPlanList');
UPDATE 
      TAPGPAGE
SET   is_use = 'Y'
WHERE 1=1
AND   page_id = (SELECT page_id FROM TAPAGE WHERE 1=1 AND file_name = 'eduTrplanJobSchedPlanList');

/** 2018-02-20 김영완 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanJobDetail') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanJobTchList') ,'20','Y','LABEL','eduTch'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanJobTchList') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanJobTchDetail') ,'10','Y','LABEL','eduTch'); 

 /** 2018-02-21 장효성 KAC */       
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultPmRplPartDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListRecList') ,'005','Y','TAB','recPart');
  
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'radioIntrList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'radioIntrDetail') ,'10','Y','LABEL','radioEquipDesc'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'radioIntrDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'radioIntrInsList') ,'010','Y','TAB','radioIntrInsList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'radioIntrInsList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'radioIntrInsDetail') ,'010','Y','TAB','radioIntrInsList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'radioIntrDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'radioIntrReqList') ,'020','Y','TAB','radioIntrReqList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'radioIntrDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'radioIntrDocLibList') ,'050','Y','TAB','maDocLibList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'radioIntrDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'radioIntrDocLibDetail') ,'010','Y','TAB','maDocLibList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'radioIntrReqList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'radioIntrReqDetail') ,'010','Y','TAB','radioIntrReqList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'radioIntrReqDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqWorkResList') ,'010','Y','TAB','reqWorkResList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'radioIntrReqDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqWorkDocLibList') ,'030','Y','TAB','maDocLibList');


 /** 2018-02-22 장효성 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiFuncUserList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiFuncUserDetail') ,'010','Y','LABEL','mngFieldDesc'); 

DELETE TAPGPAGE 
WHERE c_page_id=(SELECT aa.page_id FROM TAPAGE aa WHERE aa.page_id =1135)
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
  VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStdWoTypeDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStdWorkList') ,'010','Y','LABEL','woInsProc');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStdWorkDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStdWorkDocLibList') ,'050','Y','TAB','maDocLibList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStdWorkDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStdWorkDocLibDetail') ,'010','Y','TAB','maDocLibList');

/** 2018-02-25 장효성 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStdWorkDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStdWorkDocLibList') ,'050','Y','TAB','maDocLibList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStdWorkDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStdWorkDocLibDetail') ,'010','Y','TAB','maDocLibList');


INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStdPointDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStWrkInsPrcList') ,'010','Y','TAB','maStWrkInsPrcList');

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStWrkInsPrcList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStWrkInsPrcDetail') ,'010','Y','TAB','maStWrkInsPrcList');


INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStWrkInsPrcDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStWrkInsPrcDocLibList') ,'050','Y','TAB','maDocLibList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStWrkInsPrcDocLibList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStWrkInsPrcDocLibDetail') ,'010','Y','TAB','maDocLibList');

/** 2018-02-27 김영완 KAC */
UPDATE
      TAPGPAGE
SET
      is_use = 'N'
WHERE 1=1
AND  page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngTchInfoList')
AND  c_page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngTchInfoDetail');
UPDATE
      TAPGPAGE
SET
      key_no = 'wrkHist'
WHERE 1=1
AND   page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngTchDetail')
AND   c_page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngTchInfoList');


/** 2018-02-27 장효성 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultBmRplPartDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListRecList') ,'005','Y','TAB','recPart'); 

/** 2018-03-01 김영완 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrainRecordList') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrainRecordDetail') ,'10','Y','LABEL','empName'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrainRecordDetail') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrainRecordCrsList') ,'10','Y','LABEL','trainCourse'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrainRecordCrsList') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrainRecordCrsDetail') ,'10','Y','LABEL','trainDesc'); 

/** 2018-03-02 김영완 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrainRecordDetail') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrainRecordCertList') ,'20','Y','LABEL','certifi'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrainRecordCertList') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrainRecordCertDetail') ,'10','Y','LABEL','certifiDesc'); 

INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrainRecordDetail') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrainRecordWorkList') ,'30','Y','LABEL','wrkHist'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrainRecordWorkList') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrainRecordWorkDetail') ,'10','Y','LABEL','wrkHist'); 

/** 2018-03-01 김영완 KAC */
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCourseList') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCourseDetail') ,'10','Y','LABEL','course'); 
        
/** 2018-03-08 김영완 KAC */
UPDATE 
      TAPGPAGE
SET   
      c_page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptRInsPmList')
WHERE 1=1
AND   page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptRInsDetail')
AND   c_page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptPmList')
;        
INSERT INTO TAPGPAGE(pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, REMARK)
SELECT
      sqapgpage_id.NEXTVAL AS pgpage_id
      ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptRInsPmList') AS page_id
      ,c_page_id
      ,ord_no
      ,is_use
      ,key_type
      ,key_no
      ,REMARK
FROM  TAPGPAGE
WHERE 1=1
AND   page_id = (SELECT aaa.page_id FROM TAPAGE aaa WHERE aaa.file_name = 'maWoDayRptPmList')
;
UPDATE 
      TAPGPAGE
SET   
      c_page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptFuncInsPmList')
WHERE 1=1
AND   page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptFuncInsDetail')
AND   c_page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptPmList')
;      
INSERT INTO TAPGPAGE(pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, REMARK)
SELECT
      sqapgpage_id.NEXTVAL AS pgpage_id
      ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptFuncInsPmList') AS page_id
      ,c_page_id
      ,ord_no
      ,is_use
      ,key_type
      ,key_no
      ,REMARK
FROM  TAPGPAGE
WHERE 1=1
AND   page_id = (SELECT aaa.page_id FROM TAPAGE aaa WHERE aaa.file_name = 'maWoDayRptPmList')
;
UPDATE 
      TAPGPAGE
SET   
      c_page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptFInsPmList')
WHERE 1=1
AND   page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptFInsDetail')
AND   c_page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptPmList')
;      
INSERT INTO TAPGPAGE(pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, REMARK)
SELECT
      sqapgpage_id.NEXTVAL AS pgpage_id
      ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptFInsPmList') AS page_id
      ,c_page_id
      ,ord_no
      ,is_use
      ,key_type
      ,key_no
      ,REMARK
FROM  TAPGPAGE
WHERE 1=1
AND   page_id = (SELECT aaa.page_id FROM TAPAGE aaa WHERE aaa.file_name = 'maWoDayRptPmList')
;
UPDATE 
      TAPGPAGE
SET   
      c_page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptRadioInsPmList')
WHERE 1=1
AND   page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptRadioInsDetail')
AND   c_page_id = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptPmList')
;      
INSERT INTO TAPGPAGE(pgpage_id, page_id, c_page_id, ord_no, is_use, key_type, key_no, REMARK)
SELECT
      sqapgpage_id.NEXTVAL AS pgpage_id
      ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptRadioInsPmList') AS page_id
      ,c_page_id
      ,ord_no
      ,is_use
      ,key_type
      ,key_no
      ,REMARK
FROM  TAPGPAGE
WHERE 1=1
AND   page_id = (SELECT aaa.page_id FROM TAPAGE aaa WHERE aaa.file_name = 'maWoDayRptPmList')
;

/** 2018-03-14 차한결 KAC*/
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'appReqPrcList') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'appReqPrcDetail') ,'10','Y','LABEL','appReqPrcList');
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) VALUES( SQAPGPAGE_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'appReqPrcDetail') ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'appReqPrcLineList') ,'10','Y','LABEL','appLine');

/** 2018-03-19 김영완 KAC*/
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoPtHistList') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoPtHistDetail') ,'10','Y','LABEL','partNameSize'); 
INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoPtHistDetail') 
        ,(SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoPtHistDateList') ,'10','Y','MENU','PTISSERPINTFHIST'); 
