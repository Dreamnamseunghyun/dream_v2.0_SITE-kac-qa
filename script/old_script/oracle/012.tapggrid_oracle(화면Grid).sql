---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-11   박철완 최초 생성*/ 
---------------------------------------------------------------------------------------------------------------------------------------------------

  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovAssetPopup') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovButtonPopup') ,'gridbox','버튼 리스트','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovCtCtrPopup') ,'gridbox','CP 리스트','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovDeptPopup') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovEmpPopup') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovEqAppPopup') ,'gridbox','설비기안 품의서 목록 팝업','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovEqAsmbPopup') ,'gridbox','설비부위 팝업 리스트','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovEqCtgAsmbPopup') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovEqCtgPopup') ,'gridbox','설비종류 리스트','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovEqLocPopup') ,'gridbox','위치분류 리스트','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovEquipPopup') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovLangPopup') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovMenuPopup') ,'gridbox','메뉴 리스트 팝업','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovPagePopup') ,'gridbox','페이지 리스트','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovPartsPopup') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovPtAppPopup') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovSysDirPopup') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovTablePopup') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovUserPopup') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovUsrDirPopup') ,'gridbox','사용자 코드 팝업','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovVendorPopup') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovWhPopup') ,'gridbox','사용창고 리스트','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maBatchMngList') ,'gridbox','배치작업 프로시져 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maBdPointList') ,'gridbox','이상점검조치 목록 ','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maBmActList') ,'gridbox','고장조치작업 리스트','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maBmEqList') ,'gridbox','설비별고장분석 리스트','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maBtnMngList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maCdSysCodeList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maCdSysList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maCdUsrCdList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maCdUsrList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maConfigList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maDeptList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maDocCntrCdList') ,'gridbox','일반자료실 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maDocCntrEcList') ,'gridbox','동종기계정보 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maDocImgList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maDocLibList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEmpList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqCatalogList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqCtgAsmbList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqCtgPartList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqLocList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMngList') ,'gridbox','설비담당자별 설비 조회','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrAsmbList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrAssetList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrHistList') ,'gridbox','설비변경이력 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrPartList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrSpecList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrVendorList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqNotesAppList') ,'gridbox','설비기안 리스트 ','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maFailureList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maGrdMngColList') ,'gridbox','설명 ','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maGrdMngList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maGrdUsrColList') ,'gridbox','사용자 화면 컬럼 정의 페이지','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maLangMngList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maLinkMenuList') ,'gridbox','유저 연결메뉴 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maMailList') ,'gridbox','메일수신자 설정 리스트','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maMailUsrList') ,'gridbox','메일 수신자 리스트','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maMenuMngList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maMyMenuList') ,'gridbox','사용자메뉴','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPgMngBtnList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPgMngList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPgMngPageList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmMstrList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmMstrPartList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmMstrPointList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmYearPtSchedList') ,'dategridbox','연간부품사용일정 일자별 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmYearPtSchedList') ,'gridbox','연간부품사용일정','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmYearPtSchedList') ,'partsgridbox','연간부품사용일정 부품별','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtBudgetList') ,'gridbox','예산계획','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtDeptBgList') ,'gridbox','부서별 예산금액 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtMstrEqPartList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtMstrList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtMstrUsedDeptList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtMstrVendorList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtRecList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtRecStatList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtRepAppList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtRepList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtRepStatList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtStckList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtWhList') ,'gridbox','부품창고 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maSesMngList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maUserList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maUsrGrpAuthList') ,'gridbox','권한 설정 ','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maUsrGrpList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maVendorList') ,'gridbox','관련업체를 확인하는 리스트 box','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoLinepfDayList') ,'gridbox','일별 라인가동 내역 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoLinepfList') ,'gridbox','라인가동내역 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoMonthSchedList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoMonthWoList') ,'gridbox','작업결과 리스트','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoPtHistList') ,'gridbox','자재사용이력 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultCraftList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMstrList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPartList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPointList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoYearSchedList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maStdPointList') ,'gridbox','','10'); 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-12   김정우 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TAPGGRID(pggrid_id,page_id,grid_obj_id,description)
values(SQAPGGRID_ID.nextval,(select page_id FROM TAPAGE WHERE file_name='maEqBmList'),'gridbox','설비고장내역 리스트');
INSERT INTO TAPGGRID(pggrid_id,page_id,grid_obj_id,description)
values(SQAPGGRID_ID.nextval,(select page_id FROM TAPAGE WHERE file_name='maPmRepList'),'gridbox','예방수리내역 리스트');
INSERT INTO TAPGGRID(pggrid_id,page_id,grid_obj_id,description)
values(SQAPGGRID_ID.nextval,(select page_id FROM TAPAGE WHERE file_name='maPmPointList'),'gridbox','예방점검내역 리스트');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-12   김정우 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-12   노정현 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TAPGGRID(PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION) 
VALUES(SQAPGGRID_ID.NEXTVAL,  (SELECT page_id FROM TAPAGE WHERE file_name='maNstGrpList'), 'gridbox', '무정지대표라인');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-12   노정현 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-16   김정우 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TAPGGRID(pggrid_id,page_id,grid_obj_id,description)
values(SQAPGGRID_ID.nextval,(select page_id FROM TAPAGE WHERE file_name='maStdPointHdrList'),'gridbox','예방작업표준항목 리스트');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-16   김정우 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-17   노정현 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL, (SELECT page_id  FROM TAPAGE WHERE file_name ='maEqDocLibList'), 'gridbox', '10');
INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL, (SELECT page_id  FROM TAPAGE WHERE file_name ='maWoDocLibList'), 'gridbox', '10');
INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL, (SELECT page_id  FROM TAPAGE WHERE file_name ='maPtDocLibList'), 'gridbox', '10');
INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL, (SELECT page_id  FROM TAPAGE WHERE file_name ='maDocImgPopList'), 'gridbox', '10');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-17   노정현 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-19   김정우 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovUsrGrpPopup') ,'gridbox','권한 리스트 팝업','10'); 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-19   김정우 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-24   김정우 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultStPointList') ,'gridbox','','10'); 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-24   김정우 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-26   김정우 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maQnaList') ,'gridbox','','10'); 

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maQnaAnsList') ,'gridbox','','10'); 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-26   김정우 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-30   김정우 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtBuyReqHdrList') ,'gridbox','','10'); 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-30   김정우 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-31   이규선 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtPurReqList') ,'gridbox','현장구매신청 리스트',''); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-05-31   이규선 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------=======
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-06-01   김정우 구매요청 item 페이지 그리드 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtBuyReqList') ,'gridbox','구매신청 item 리스트',''); 

---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-06-01   김정우 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------=======
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-06-02   김정우 자재검색팝업2 추가작업시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------=======
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovReqPartsPopup') ,'gridbox','','10'); 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-06-02   김정우 추가작업 끝 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------=======
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-06-09   김정우 월간작업일정 작업결과 상세 탭페이지 그리드 추가작업 시작 */ 
---------------------------------------------------------------------------------------------------------------------------------------------------=======
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMonthCraftList') ,'gridbox','','10'); 

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMonthPartList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMonthPointList') ,'gridbox','','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultMonthStPointList') ,'gridbox','','10'); 
INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL, (SELECT page_id  FROM TAPAGE WHERE file_name ='maWoMonthDocLibList'), 'gridbox', '10');
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-06-09   김정우 월간작업일정 작업결과 상세 탭페이지 그리드 추가작업 끝 */
---------------------------------------------------------------------------------------------------------------------------------------------------=======
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-06-13   김정우 예방작업 관련 추가작업 시작 */ 
-------------------------------------------------------------------------------------------------------------------------------------------
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmEqClnList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmEqOilList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPmOilPartList') ,'gridbox','','10'); 
---------------------------------------------------------------------------------------------------------------------------------------------------
/*2016-06-13   김정우 예방작업 관련 추가작업 끝 */ 
-------------------------------------------------------------------------------------------------------------------------------------------

/** 2016-06-14 노정현 일일작업일지확인 그리드 추가 */  
INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDailyList'), 'gridbox', '일일작업일지확인 목록', '10');
 
/** 2016-06-15 김정우 작업결과 작업자,점검항목,사용부품 그리드 추가 */  
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmInsCraftList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmInsPointList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRprCraftList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRplCraftList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmRplPartList') ,'gridbox','','10'); 
/** 2016-06-15 김정우 작업결과 작업자,점검항목,사용부품 그리드 추가 끝*/  
/** 2016-06-16 김정우 작업결과 작업자,점검항목,사용부품 그리드 추가 시작*/  
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultClnList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmClnCraftList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultOilList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultPmOilCraftList') ,'gridbox','','10'); 
/** 2016-06-16 김정우 작업결과 작업자,점검항목,사용부품 그리드 추가 끝*/  
/** 2016-06-20 김정우 작업결과 작업자,점검항목,사용부품 그리드 추가 시작*/  
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRprCraftList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRplCraftList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmRplPartList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmOilCraftList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultBmOilPartList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRprCraftList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRplCraftList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultCmRplPartList') ,'gridbox','','10'); 
/** 2016-06-20 김정우 작업결과 작업자,점검항목,사용부품 그리드 추가 끝*/  

/** 2016-06-22 노정현 결재페이지 관련 추가  */

INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'appPrcList') , 'gridbox', '결재자 목록', '10');
INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL,  (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maAppPrcList'), 'gridbox', '결재자 이력 목록', '5');
INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL,  (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maAppLineList'), 'gridbox', '결재선 목록', '10');
INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maAppLineUsrList'), 'gridbox', '결재선 유저 목록', '5');
INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL,  (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maAppLinePopupList'), 'gridbox', '결재선 목록 팝업', '10');
INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maAppLineUsrPopupList'), 'gridbox', '결재선 유저 목록 팝업', '5');
   
   INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'appReadyList'), 'gridbox', '결재대기 목록', '10');
   
   /** 2016-06-28 김정우 무상입고 그리드 추가 */
   
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtFcRecList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPgMngFieldList') ,'gridbox','','10');



/** 2016-06-29 노정현 월별보전목표 그리드 추가 */
INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maMtGoalList'), 'gridbox', '월별보전목표 목록', '10');
/** 2016-06-30 김정우 라인가동계획 그리드 추가 */
INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maLineRunPlanList'), 'gridbox', '라인가동계획 목록', '10');

INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maLnGoalList'), 'gridbox', '라인별투자목표금액 목록', '10');

/** 2016-07-06 김정우 작업결과 교육자 그리드 추가 */
   
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultTrEleCraftList') ,'gridbox','','10'); 
/** 2016-07-07 김정우 설비구성품 그리드 추가 */

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maEqMstrItemsList') ,'gridbox','','10'); 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovMesLinePopup') ,'gridbox','','10');


/** 2016-07-18 부품출고 확정  */
INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPtIssList'), 'gridbox', '부품출고확정 목록', '10');

INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovWoPopup'), 'gridbox', '작업검색 팝업', '10');
/** 2016-07-27 김정우 월별재고목표  추가 */
INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maMonthStockGoalList'), 'gridbox', '월별재고목표 그리드', '10');/** 2016-07-27 김정우 월별재고목표 버튼 추가 */
/** 2016-07-28 김정우 Working Calendar  추가 */
   INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoCalList'), 'gridbox', 'Working Calendar 그리드', '10');
   /** 2016-08-04 이규선  연간BD지표  추가 */
      INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maBmYearChart'), 'gridbox', 'Line time 그리드', '10');
   
         INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maBmYearChart'), 'rategridbox', 'Line B/D Rate 그리드', '20');
   /** 2016-08-12 김정우 일일작업일지확인 - 작업목록  추가 */
      INSERT INTO TAPGGRID
   (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES
   (SQAPGGRID_ID.NEXTVAL, (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDailyWoList'), 'gridbox', '일일작업확인 작업목록 그리드', '10');
      /** 2016-08-17 이규선 사용자메뉴 팝업   추가 */
    INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maMyMenu') ,'gridbox','권한 설정 ','10');
/** 2016-08-23 이규선 사용자메뉴 팝업   추가 */
    INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maMyLink') ,'gridbox','권한 설정 ','10'); 
/** 2016-08-23 이규선 공기구마스터   추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPttMstrList') ,'gridbox','','10'); 

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPttStckList') ,'gridbox','공기구재고 그리드','10'); 

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovWhToolPopup') ,'gridbox','공기구창고 리스트','10'); 

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovToolsPopup') ,'gridbox','','10');

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPttRecList') ,'gridbox','공기구입고 그리드','10'); 

  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPttIssList') ,'gridbox','공기구출고 그리드','10');

  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPttRtnList') ,'gridbox','공기구반납 그리드','10');

  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPttRentList') ,'gridbox','공기구대여그리드','10');

  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPttDisList') ,'gridbox','공기구폐기 그리드','10');

  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPttDisPartsList') ,'gridbox','공기구폐기자재 그리드','10');
/** 2016-09-06 박철완 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPlantMngList') ,'gridbox','','10'); 

 
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
  VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maIfPtIssList') ,'gridbox','부품출고확정 Interface','10'); 
  /** 2016-09-07 김정우 부품마스터 Interface*/
  
     INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
  VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maIfPtMstrList') ,'gridbox','부품마스터 Interface','10'); 
  /** 2016-09-07 김정우 구매청구 Interface */
    INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
  VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maIfPtPoList') ,'gridbox','구매청구 Interface','10'); 
  /**2016-09-07 김정우 부품출고처리내역 Interface */
     INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
  VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maIfPtIssErpList') ,'gridbox','부품출고처리내역 Interface','10'); 
  /**2016-09-07 김정우 재고 Interface */
    INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
  VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maIfPtStockList') ,'gridbox','재고 Interface','10'); 
    /**2016-09-08 이규선 예방작업일정 */
      INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
  VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoSchedList') ,'gridbox','예방작업일정 그리드','10'); 
   /**2016-09-07 김정우 MES 가동시간 Interface */
    INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
  VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maIfMesRunList') ,'gridbox','MES가동시간 Interface','10'); 
  
     /**2016-09-07 김정우 MES 정지시간 Interface */
    INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
  VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maIfMesStopList') ,'gridbox','MES정지시간 Interface','10'); 
  
   INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPgUsrFieldList') ,'gridbox','유저화면설정','10'); 

 /** 2016-09-12 김정우 주간작업일정 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoWeekWoList') ,'gridbox','주간작업일정 리스트','10'); 

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqBdChart') ,'gridbox','설비별 BD 현황','10');
 
   /** 2016-09-21 이규선 월간BD라인 추가 */
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maBmMonthLineChart') ,'gridbox','월간 BD 현황','10');
   INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maBmMonthLineChart') ,'detailgridbox','월간 BD 현황 Detail','10');
    INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maBmMonthLineChart') ,'dailygridbox','월간 BD 현황 Daily','10')
 
   INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maDbList') ,'gridbox','Dashboard List','10'); 
  /** 2016-10-10 김정우 작업그룹 LOV POPUP 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovWkCtrPopup') ,'gridbox','작업그룹  리스트','10'); 

    /** 2016-10-13 김정우 그리드 추가 */
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtPoList') ,'gridbox','발주이력  리스트','10'); 

     /** 2016-10-17 김정우 그리드 추가 */
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWkCtrList') ,'gridbox','작업그룹  리스트','10'); 

     /** 2016-10-21 노정현 그리드 추가 */
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovPlantPopup') ,'gridbox','플랜트(Plant)','10'); 

/** 2016-10-24 노정현 그리드 추가 */
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPtIssEmgList') ,'gridbox','긴급출고','10'); 
/** 2016-10-24 김정우  추가 */
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maResList') ,'gridbox','언어 리스트','10'); 
  
/** 2016-10-26 노정현  추가 */
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovEmgPartPopup') ,'gridbox','긴급출고 Popup','5'); 
    
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maIfPtRecList') ,'gridbox','ERP S/Parts Rec','10'); 

/** 2016-10-28 김정우 금형관리 추가 */
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maMoldsList') ,'gridbox','금형관리 리스트','5'); 

/** 2016-11-01 이규선 라인고장율  추가 */
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maMonitorPopup') ,'detailgridbox','라인별 고장율 팝업','5'); 

/** 2016-11-03 노정현 HelpDesk 추가 */
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maHelpList') ,'gridbox','HelpDesk','10'); 


/** 2016-11-16 노정현 개선진행현황 추가 */
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWrkImpList') ,'gridbox','개선진행현황[Imp.Progress Status]','10'); 
/** 2016-11-22 김정우  추가 */
   INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maGlStockList') ,'gridbox','공장별 현재고','10'); 

/** 2017-01-05 김정우 작업시간 설정 */

    INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maLineTimeList') ,'gridbox','라인가동설정 라인리스트','10'); 
    INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maLineTimeDowList') ,'gridbox','라인가동설정 요일별 리스트','10'); 

/**2017-01-10 김정우 추가 */

    INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoDailyActList') ,'gridbox','일일작업-Main Activities','10'); 

-----------------------------------------------------------------------------
--------------------------------유한킴벌리 patch완료 2017.01.13일-------------------
-----------------------------------------------------------------------------

/** 2017-01-18 김정우 작업요청 추가 */
        INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoReqList') ,'gridbox','작업요청 리스트 ','10'); 
        INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoReqResList') ,'gridbox','처리사항 리스트 ','10'); 

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, HEIGHT)
 VALUES (SQAPGGRID_ID.NEXTVAL, (SELECT page_id  FROM TAPAGE WHERE file_name ='maWoReqDocLibList'), 'gridbox', '10');
   
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, HEIGHT)
 VALUES (SQAPGGRID_ID.NEXTVAL, (SELECT page_id  FROM TAPAGE WHERE file_name ='maWoReqResDocLibList'), 'gridbox', '10');
   
/** 2017-01-25 김정우 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, HEIGHT)
 VALUES (SQAPGGRID_ID.NEXTVAL, (SELECT page_id  FROM TAPAGE WHERE file_name ='maWoDayRptList'), 
'gridbox', '10');
 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, HEIGHT)
 VALUES (SQAPGGRID_ID.NEXTVAL, (SELECT page_id  FROM TAPAGE WHERE file_name ='maWoDayRptWoList'), 
'gridbox', '10');
 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, HEIGHT)
 VALUES (SQAPGGRID_ID.NEXTVAL, (SELECT page_id  FROM TAPAGE WHERE file_name 
='maWoDayRptDocLibList'), 'gridbox', '10');
/** 2017-03-02 김정우 추가 */

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, HEIGHT)
 VALUES (SQAPGGRID_ID.NEXTVAL, (SELECT page_id  FROM TAPAGE WHERE file_name 
='maWoTopFiveList'), 'gridbox', '10');


/*** 2017-03-09  노정현 추가 */

              
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, HEIGHT)
 VALUES (SQAPGGRID_ID.NEXTVAL, (SELECT page_id  FROM TAPAGE WHERE file_name ='maWrkImpCnDocList'), 'gridbox', '10');
 
  -----------------------------------------------------------------------------
--------------------------------유한킴벌리 patch완료 2017.03.15일-------------------
-----------------------------------------------------------------------------
 
 
 /** 2017-03-21 노정현 추가  */
 
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mcMenuList') ,'gridbox','','10'); 


 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'mcUserList') ,'gridbox','','10'); 

   

/** 2017-03-24 김정우 추가 */

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPgMngGrdList') ,'gridbox',' ','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maPgMngGrdColList') ,'gridbox','','10'); 


/** 2017-04-04 이규선 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maTableList') ,'gridbox',' ','10');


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

/** 2017-04-07 이규선 추가 */
   INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maTableColList') ,'gridbox',' ','10');
-----------------------------------------------------------------------------


/** 2017-04-07 노정현 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'mcDataSelectList') ,'gridbox','사용자데이터 조회','10');

/** 2017-04-10 이규선 추가 */
    INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovRefColumnPopup') ,'gridbox','데이터 테이블','8'); 

    INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovRefColumnPopup') ,'columngridbox','데이터 컬럼 테이블','8');


-----------------------------------------------------------------------------
--------------------------------유한킴벌리 patch완료 2017.04.12일-------------------
-----------------------------------------------------------------------------

/** 2017-05-17 노정현 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maUserRptList') ,'gridbox','사용자레포트 조회','10');

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maUserRptTableList') ,'gridbox','사용자레포트 테이블','3');

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maUserRptJoinList') ,'gridbox','사용자레포트 조인','3');

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maUserRptColList') ,'gridbox','사용자레포트 컬럼','5');

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maUserRptParamList') ,'gridbox','사용자레포트 조건','5');

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maUserRptOrdList') ,'gridbox','사용자레포트 정렬','3');


/** 2017-07-04 이규선  */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'partAdjStkTakeList') ,'gridbox','부품실사 목록','10');


/** 2017-07-04 박철완  */
insert into tapggrid(pggrid_id, page_id, grid_obj_id,description, height)
values(sqapggrid_id.nextval, (select page_id from tapage where file_name = 'maEqMstrMoldList'), 'gridbox','금형목록 리스트','10')
;

/*금형생산 품목 리스트 페이지에 그리드 추가.*/
insert into tapggrid(pggrid_id, page_id, grid_obj_id,description, height)
values(sqapggrid_id.nextval, (select page_id from tapage where file_name = 'maEqMstrMoldProdList'), 'gridbox','금형생산품목 리스트','10')
;

/*금형갱신이력 리스트 페이지에 그리드 추가.*/
insert into tapggrid(pggrid_id, page_id, grid_obj_id,description, height)
values(sqapggrid_id.nextval, (select page_id from tapage where file_name = 'maEqMstrMoldModHistList'), 'gridbox','금형갱신이력 리스트','10')
;



/** 2017-07-05 차한결 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'assetListTcycleList') ,'gridbox','교정주기 List','');

/** 2017-07-06 이규선 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'partAdjStkTakeItemList') ,'gridbox','부품 List','');


/** 2017-07-07 차한결 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workListCavalList') ,'gridbox','측정값List','10'); 

/** 2017-07-11 김정우 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'consultCompTerminalList') ,'gridbox','Access Terminal List Grid','10'); 

/** 2017-07-11 노정현 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'failLibraryList') ,'gridbox','고장Library','10'); 


/** 2017-07-11 차한결 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'workPmListEquipList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workPmListSchdList') ,'gridbox','','10');
 
/** 2017-07-12 이규선 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'orgEmpCertList') ,'gridbox','자격증 Grid','10'); 

  /** 2017-07-13 이규선 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'orgEmpTrainList') ,'gridbox','교육 Grid','10'); 

  /** 2017-07-17 이규선 추가 */
     INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'lovEduPopup') ,'gridbox','교육 리스트','8'); 

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'lovCertPopup') ,'gridbox','자격증 리스트','8'); 


INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'certList') ,'gridbox','자격증 리스트','10'); 
 


/** 2017-07-18 노정현 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'docCtgList') ,'gridbox','문서분류체계 Grid','10');

/** 2017-07-19 이규선 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduList') ,'gridbox','교육과정 리스트','10');

/** 2017-07-19 노정현 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'docCtgLov') ,'gridbox','문서분류체계 LOV Grid','10');

/** 2017-07-20 노정현 추가  */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maEqPartDocLibList') ,'gridbox','설비Part 첨부문서 Grid','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maEqUtilityDocLibList') ,'gridbox','설비Util 첨부문서 Grid','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maEqVehicleDocLibList') ,'gridbox','설비Vehicle 첨부문서 Grid','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maEqBuildingDocLibList') ,'gridbox','설비Building 첨부문서 Grid','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maEqToolDocLibList') ,'gridbox','설비Tool 첨부문서 Grid','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maEqMoldDocLibList') ,'gridbox','설비Mold 첨부문서 Grid','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maPtDocLibList') ,'gridbox','자재마스터 첨부문서 Grid','10');

  /** 2017-07-21 차한결 추가  */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'consultCompWrkcalList') ,'gridbox','근무일달력 목록','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'consultCompListLov') ,'gridbox','회사 팝업','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'consultCompWrkcalDowsetList') ,'gridbox','휴무요일 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'consultCompWrkcalDaysetList') ,'gridbox','휴무일 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'consultCompWrkcalLov') ,'gridbox','근무달력 팝업','10');
 
 /** 2017-07-21 노정현 추가  */
 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoDocLibList') ,'gridbox','Work 첨부문서 Grid','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPmInsDocLibList') ,'gridbox','Work 첨부문서 Grid','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPmRprDocLibList') ,'gridbox','Work PMRPR 첨부문서 Grid','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPmRplDocLibList') ,'gridbox','Work PMRPL 첨부문서 Grid','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPmClnDocLibList') ,'gridbox','Work PMCLN 첨부문서 Grid','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPmOilDocLibList') ,'gridbox','Work PMOIL 첨부문서 Grid','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultBmRprDocLibList') ,'gridbox','Work BMRPR 첨부문서 Grid','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultBmRplDocLibList') ,'gridbox','Work PMRPL 첨부문서 Grid','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultBmOilDocLibList') ,'gridbox','Work BMOIL 첨부문서 Grid','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultCmRprDocLibList') ,'gridbox','Work CMRPR 첨부문서 Grid','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultCmRplDocLibList') ,'gridbox','Work CMRPL 첨부문서 Grid','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultTrEleDocLibList') ,'gridbox','Work TRELE 첨부문서 Grid','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPmGmDocLibList') ,'gridbox','Work PMGM 첨부문서 Grid','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPmCalDocLibList') ,'gridbox','Work PMCAL 첨부문서 Grid','10');

/** 2017-07-25 이규선 추가  */
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmFfailList') ,'gridbox','기능고장 목록','10');
 
     INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmFfailItemList') ,'gridbox','기능고장 그리드','10');
 
 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmFfailDocLibList') ,'gridbox','RCM 기능고장 첨부문서 Grid','10');


 
   INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmFuncEqList') ,'gridbox','고장부위 목록','10');
 
     INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmFuncEqItemList') ,'gridbox','고장부위 그리드','10');
 
 
  /** 2017-07-29 박철완 추가 */
 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'certEmpList') ,'gridbox','자격증 보유사원','10');


INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduEmpList') ,'gridbox','교육이수 사원','10');


/** 2017-07-31 박철완 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workCalPmRInsYearList') ,'gridbox','예방점검리스트','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workCalPmRInsMonthList') ,'gridbox','예방점검리스트','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workCalPmRInsPeriodList') ,'gridbox','예방점검리스트','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workCalPmDInsMonthList') ,'gridbox','예방점검리스트','10');

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'certRptEmpList') ,'gridbox','자격증 보유현황','10');

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduRptEmpList') ,'gridbox','교육이수이력','10');


/** 2017-07-31 이규선 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'lovRcmListPopup') ,'gridbox','System 분석 리스트','8'); 

/** 2017-08-01 노정현 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmFmeaList') ,'gridbox','FMEA','8'); 


/** 2017-08-02 노정현 추가  */

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmFmeaCrityList') ,'gridbox','FMEA Crity','8'); 

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmFmeaDocLibList') ,'gridbox','RCM FMEA첨부문서 Grid','10');


  /** 2017-08-02 차한결 추가 */
INSERT INTO tapggrid 
SELECT 
SQAPGGRID_ID.NEXTVAL,
(SELECT page_id FROM tapage WHERE file_name = 'workPmListRprEquipList'),
x.grid_obj_id,x.description,x.height
 FROM tapggrid x, tapage z
WHERE z.page_id = x.page_id
AND z.file_name = 'workPmListEquipList';

INSERT INTO tapggrid 
SELECT 
SQAPGGRID_ID.NEXTVAL,
(SELECT page_id FROM tapage WHERE file_name = 'workPmListRplEquipList'),
x.grid_obj_id,x.description,x.height
 FROM tapggrid x, tapage z
WHERE z.page_id = x.page_id
AND z.file_name = 'workPmListEquipList';

INSERT INTO tapggrid 
SELECT 
SQAPGGRID_ID.NEXTVAL,
(SELECT page_id FROM tapage WHERE file_name = 'workPmListGmEquipList'),
x.grid_obj_id,x.description,x.height
 FROM tapggrid x, tapage z
WHERE z.page_id = x.page_id
AND z.file_name = 'workPmListEquipList';

INSERT INTO tapggrid 
SELECT 
SQAPGGRID_ID.NEXTVAL,
(SELECT page_id FROM tapage WHERE file_name = 'workPmListRInsEquipList'),
x.grid_obj_id,x.description,x.height
 FROM tapggrid x, tapage z
WHERE z.page_id = x.page_id
AND z.file_name = 'workPmListEquipList';

INSERT INTO tapggrid 
SELECT 
SQAPGGRID_ID.NEXTVAL,
(SELECT page_id FROM tapage WHERE file_name = 'workPmListDInsEquipList'),
x.grid_obj_id,x.description,x.height
 FROM tapggrid x, tapage z
WHERE z.page_id = x.page_id
AND z.file_name = 'workPmListEquipList';

INSERT INTO tapggrid 
SELECT 
SQAPGGRID_ID.NEXTVAL,
(SELECT page_id FROM tapage WHERE file_name = 'workPmListEInsEquipList'),
x.grid_obj_id,x.description,x.height
 FROM tapggrid x, tapage z
WHERE z.page_id = x.page_id
AND z.file_name = 'workPmListEquipList';

INSERT INTO tapggrid 
SELECT 
SQAPGGRID_ID.NEXTVAL,
(SELECT page_id FROM tapage WHERE file_name = 'workPmListInsEquipList'),
x.grid_obj_id,x.description,x.height
 FROM tapggrid x, tapage z
WHERE z.page_id = x.page_id
AND z.file_name = 'workPmListEquipList';

INSERT INTO tapggrid 
SELECT 
SQAPGGRID_ID.NEXTVAL,
(SELECT page_id FROM tapage WHERE file_name = 'workPmListCalEquipList'),
x.grid_obj_id,x.description,x.height
 FROM tapggrid x, tapage z
WHERE z.page_id = x.page_id
AND z.file_name = 'workPmListEquipList';


/** 2017-08-02 이규선 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmTaskMapList') ,'gridbox','Task Selection Map','10');

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmTaskMapItemList') ,'gridbox','Task Selection Item Map','10');

/** 2017-08-03 노정현 추가  */


INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmPmtaskList') ,'gridbox','PMTASK','8'); 

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmPmtaskMapList') ,'gridbox','PMTASK MAP','8'); 

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmPmtaskDocLibList') ,'gridbox','PMTASK DOC','8');


/**  2017-08-04 노정현 추가 */

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmPmtaskCndtList') ,'gridbox','PMTASK_CNDT','8'); 

/**  2017-08-08 이규선 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'lovTaskMapPopup') ,'gridbox','질의번호 Popup','8'); 

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'lovRcmEqCtgAsmbPopup') ,'gridbox','RCM 부위 Popup','8'); 

 /** 2017-08-08 차한결 추가  */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmSysList') ,'gridbox','System분석 목록','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmSysList') ,'gridbox','System분석 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmSysFDefList') ,'gridbox','기능정의 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmSysFEnvList') ,'gridbox','운전환경 목록','10'); 
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmSysEqList') ,'gridbox','설비설정 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmSysEqAsmbList') ,'gridbox','설비부위 목록','10');
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmSysEmpList') ,'gridbox','분석자 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmSysDocLibList') ,'gridbox','SYSTEM 첨부문서','8');




/** 2017-08-08 김정우 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'consultPgmGuideList') ,'gridbox','Program Guide List Grid','8'); 
/** 2017-08-08 김정우 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmCrityList') ,'gridbox','Criticality Matrix List Grid','8');

/** 2017-08-09 노정현 추가  */

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmCrityValLov') ,'gridbox','RCM Critical LOV Grid','8'); 

/** 2017-08-09 장효성 추가  */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultCompDeptList') ,'gridbox','Consult Dept List Grid','8');


/** 2017-08-09 노정현 추가  */


INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmPmtaskCrityList') ,'gridbox','PMTASK_Crity','8'); 


/** 2017-08-10 김정우 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmCrityColList') ,'gridbox','Criticality Matrix Col List Grid','8'); 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmCrityRowList') ,'gridbox','Criticality Matrix Row List Grid','8'); 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmCrityValList') ,'gridbox','Criticality Matrix Value List Grid','8'); 

/** 2017-08-10 노정현 추가 */



INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'mgrUsrgrpPageList') ,'gridbox','AUTH PAGE','8'); 

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'mgrUsrgrpBtnList') ,'gridbox','AUTH PAGE','8'); 

 /**  2017-08-17 이규선 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'lovEquipCtgPopup') ,'gridbox','설비부위 Popup','8'); 

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'invtPrcTpList') ,'gridbox','구매절차 Grid','8'); 


/**  2017-08-21 김영주 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'consultCompUserList') ,'gridbox','Company User List Grid','8'); 


/** 2017-08-22 이근환 추가  */

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'consultCompEmpList') ,'gridbox','','10'); 
 
 /** 2017-08-22 장효성 추가  */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'invtPrcTpItemList') ,'gridbox','구매절차 Grid','8'); 

/** 2017-08-22 노정현 추가 */

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'invtList') ,'gridbox','Equip. Invt.','8'); 

/**  2017-08-23 김영주 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assAssetList') ,'gridbox','설비등급 평가 List Grid','8'); 

  /** 2017-08-23 김정우 추가 */
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'assBaseList') ,'gridbox','설비등급 평가기준 List Grid','8');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'assBaseGradeList') ,'gridbox','등급기준 List Grid','8');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'assBasePointList') ,'gridbox','평가항목 List Grid','8');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'assBasePointValList') ,'gridbox','평가기준 List Grid','8');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'assBaseDocLibList') ,'gridbox','설비등급 평가기준 첨부문서 Grid','8');



/** 2017-08-24 박철완 작업요청 추가 */
        INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqWorkList') ,'gridbox','작업요청 리스트 ','10'); 
        INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'reqWorkResList') ,'gridbox','처리사항 리스트 ','10'); 

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, HEIGHT)
 VALUES (SQAPGGRID_ID.NEXTVAL, (SELECT page_id  FROM TAPAGE WHERE file_name ='reqWorkDocLibList'), 'gridbox', '10');
   
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, HEIGHT)
 VALUES (SQAPGGRID_ID.NEXTVAL, (SELECT page_id  FROM TAPAGE WHERE file_name ='reqWorkResDocLibList'), 'gridbox', '10');
 
 
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'assetListMstrToolsList') ,'gridbox','','10'); 


/** 2017-08-24 김정우 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eqLocValLov') ,'gridbox','위치분류 AC 리스트','10'); 
 /** 2017-08-24 노정현 추가  */
 
 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'invtPhaseList') ,'gridbox','Equip. Invt.','8'); 

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'invtDocLibList') ,'gridbox','Eq. Doc. List','8');

/** 2017-08-24 장효성 추가  */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'invtPrcTpItemDocLibList') ,'gridbox','구매절차 첨부문서 List Grid','8');

/** 2017-08-24 노정현 추가 */


INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'invtPrcList') ,'gridbox','Investment Progress','8'); 


 /** 2017-08-24 김정우 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'plantValLov') ,'gridbox','공장 AC 리스트','10'); 

 /** 2017-08-25 이근환 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'mgrWorkflowList') ,'gridbox','시스템관리 - 승인Flow 목록','10'); 

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'mgrWorkflowPhaseList') ,'gridbox','승인Flow 절차 목록','10'); 


 /** 2017-08-28 김정우 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'assBaseValLov') ,'gridbox','설비등급 평가기준 AC 리스트','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'assBasePointValValLov') ,'gridbox','평가항목 평가기준 AC 리스트','10'); 
 
 /** 2017-08-29 노정현 추가  */

 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'invtPrcDocLibList') ,'gridbox','Investment Prc Doc List','8');


/** 2017-08-30 김영주 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assAssetScoreList') ,'gridbox','평가점수 List Grid','8');

/** 2017-08-30 노정현 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListGnlCaEqList') ,'gridbox','Calib Eq.','8'); 


 /** 2017-08-31 김정우 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'tableValLov') ,'gridbox','테이블 AC 리스트','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'tableColValLov') ,'gridbox','테이블 컬럼 AC 리스트','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'partsValLov') ,'gridbox','부품 컬럼 AC 리스트','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'ehMenuValLov') ,'gridbox','컨설트 메뉴 AC 리스트','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'langValLov') ,'gridbox','다국어 AC 리스트','10');
 
 /** 2017-08-31 노정현  */
 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'listOfSysVal') ,'gridbox','Systom Code LOV for AC','8'); 


INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovUserAcList') ,'gridbox','USER LOV for AC','8'); 


INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovEmpAcList') ,'gridbox','EMP LOV for AC','8'); 


INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovEquipAcList') ,'gridbox','Equip LOV for AC','8'); 

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovEqCtgAcList') ,'gridbox','Equip CTG LOV for AC','8'); 
 


 /** 2017-09-01 장효성 추가  */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'compValLov') ,'gridbox','회사 팝업','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eqAsmbValLov') ,'gridbox','설비부위 LOV','10');
 

   /** 2017-09-01 이근환 추가  */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'rcmTaskMapListLov') ,'gridbox','Task Map List AC Lov','10'); 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'invtPrcTpLov') ,'gridbox','구매절차 AC Lov','10'); 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'invtLov') ,'gridbox','설비투자 AC Lov','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'invtPrcPhLov') ,'gridbox','구매절차 소분류 AC Lov','10'); 

 
  /** 2017-09-01 장효성 추가*/
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovTaskMapList') ,'gridbox','질의번호 Popup','8');


/** 2017-09-01 김영주 추가  */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'wrkCalListLov') ,'gridbox','근무달력 팝업','10');
 
 /** 2017-09-04 장효성 추가*/
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'crityValLov') ,'gridbox','Critycality Popup','8');

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovEduList') ,'gridbox','교육과정 LOV','8');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovCertList') ,'gridbox','자격증 LOV','8');

   /** 2017-09-04 이근환 추가  */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'pageValLov') ,'gridbox','Page AC Lov','10'); 

/** 2017-09-04 노정현 추가  */

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovVendorAcList') ,'gridbox','Vendor Popup','8');


INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultGnlCaCraftList') ,'gridbox','','10'); 


INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
values( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'maWoResultGnlCaDocLibList') ,'gridbox','','10'); 
 

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovWoAcList') ,'gridbox','Work Order Popup','8');
 /** 2017-09-05 김정우 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'wkCtrValLov') ,'gridbox','작업그룹 AC LOV Grid','8');

   /** 2017-09-05 이근환 추가  */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'menuValLov') ,'gridbox','Menu AC Lov','10'); 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'consultCompWarehouseLov') ,'gridbox','Warehouse AC Lov','10'); 

 /** 2017-09-05 김정우 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'pmValLov') ,'gridbox','작업그룹 AC LOV Grid','8');

/** 2017-09-06 김영주 추가  */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'wrkCalListLov') ,'gridbox','근무달력 팝업','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovCdUsrdAcList') ,'gridbox','상위코드 팝업','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'rcmPmtaskAcList') ,'gridbox','System 분석 팝업','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovEqToolAcList') ,'gridbox','기준측정기 팝업','10');

/** 2017-09-06 노정현 추가 */

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'deptValLov') ,'gridbox','Dept AC LOV Grid','8');

 /** 2017-09-07 이근환 추가  */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovEqCtgAsmbList') ,'gridbox','설비자산 - 설비종류 - 설비부위(Lov)','10'); 

/** 2017-09-06 노정현 추가  */

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maPtBuyReqHdrDocLibList') ,'gridbox','Pt Pr Doc List','8');

/** 2017-09-08 차한결 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workPmiList') ,'gridbox','점검작업 목록','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'workPmiDocLibList') ,'gridbox','첨부문서 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workPmiPointList') ,'gridbox','점검 목록','10');
 
   /** 2017-09-11 이근환 추가  */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovCtCtrList') ,'gridbox','Cost Center Lov','10'); 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'lovMesLineList') ,'gridbox','Mes List Lov','10'); 

 
/** 2017-09-14 김영주 추가  */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovUsrRptTabAcList') ,'gridbox','테이블명 검색 팝업','8');

  /** 2017-09-14 이근환 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'workPmListPtrlRtList') ,'gridbox','예방작업[순회](상세) - 순회코스(목록)','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'workPmListPtrlRtPointList') ,'gridbox','예방작업[순회](상세) - 순회코스(상세) - 점검내용(목록)','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'workPmListPtrlShiftList') ,'gridbox','예방작업[순회](상세) - 교대조(목록)','10'); 

   /** 2017-09-15 이규선 */
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqUtilityMstrList') ,'gridbox','설비 검색 팝업','8');

 
  /**2017-09-15 장효성 추가 */
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from TAPAGE aa where aa.file_name = 'maEqMachMstrList') ,'gridbox','생산설비 목록','10');
  
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqToolMstrList') ,'gridbox','설비 계측기','8');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqBuildingMstrList') ,'gridbox','설비 건물,토지','8');
 
   /**2017-09-19 이규선 추가 */
   INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultBmMstrList') ,'gridbox','고장작업 목록','10');
 
 
 /** 2017-09-19 김정우 추가 */
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workPmStdCalibList') ,'gridbox','교정표준값 타입  List Grid','8');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workPmStdCalibValList') ,'gridbox','표준값 List Grid','8');

 /** 2017-09-20 차한결 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workPmListWorkList') ,'gridbox','예방수리 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workPmListCalList') ,'gridbox','예방교정 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workPmListTrList') ,'gridbox','예방교육 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workPmListInsList') ,'gridbox','예방점검 목록','10');
 
  /** 2017-09-20 이규선 추가 */
     INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoCmResultMstrList') ,'gridbox','개선작업 목록','10');
 
 
 
 /**2017-09-21 김영주 추가*/
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListPointList') ,'gridbox','점검내용 목록','8');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListDocLibList') ,'gridbox','첨부문서 목록','8');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListPtrlResultList') ,'gridbox','순회일정 목록','8');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workCalPmPtrlMonthList') ,'gridbox','순회일정(월간) 목록','8');

/** 2017-09-21 김정우 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workFmeaList') ,'gridbox','고장영향성 평가 List Grid','8');

/** 2017-09-22 차한결 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workListPmiList') ,'gridbox','예방점검작업목록','10');
 
 
 /**2017-09-22 장효성 추가*/
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoResultTrMstrList') ,'gridbox','교육목록','10');
 
 /**2017-09-25 이규선 추가*/
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoPmwResultMstrList') ,'gridbox','예방수리작업목록','10');
  
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoPmpResultMstrList') ,'gridbox','교정작업목록','10');
 
/** 2017-09-26 노정현 추가 */ 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maEqPartMstrList') ,'gridbox','자산부품 목록','10');

 
/** 2017-09-26 김정우 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListSclCaEqList') ,'gridbox','Calib Eq.','8'); 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultSclCaCraftList') ,'gridbox','','10'); 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultSclCaDocLibList') ,'gridbox','','10'); 

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListPrsCaEqList') ,'gridbox','Calib Eq.','8'); 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPrsCaCraftList') ,'gridbox','','10'); 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoResultPrsCaDocLibList') ,'gridbox','','10'); 

/** 2017-09-26 김영주 추가  */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovUsrGrpAcList') ,'gridbox','권한명 검색 팝업','8');
 
/** 2017-09-28 김영주 추가  */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workFmeaReqList') ,'gridbox','고장영향성 평가요청 List Grid','8');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workFmeaResList') ,'gridbox','고장영향성 평가접수 List Grid','8');

/** 2017-10-11 이규선 추가  */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPtRecSerialList') ,'gridbox','시리얼 List Grid','8'); 

/** 2017-10-11 이근환 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'daewoongKpiOeeDailyList') ,'gridbox','외부Interface - 설비종합효율 - 설비효율(일별)','10'); 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'daewoongKpiOeeDailyDetailList') ,'gridbox','외부Interface - 설비종합효율 - 설비효율(일별) - 상세 리스트','10'); 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'daewoongKpiOeeMonthlyList') ,'gridbox','외부Interface - 설비종합효율 - 설비효율(월별)','10'); 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'daewoongKpiOeeMonthlyDetailList') ,'gridbox','외부Interface - 설비종합효율 - 설비효율(월별) - 상세 리스트','10'); 

/**2017-10-13 김정우 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduEmpDocLibList') ,'gridbox','교육이수 DOC','8');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'certEmpDocLibList') ,'gridbox','자격증 DOC','8');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'orgEmpTrainDocLibList') ,'gridbox','교육이수 DOC','8');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'orgEmpCertDocLibList') ,'gridbox','자격증 DOC','8');

/** 2017-10-16 김영주 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmCheckList') ,'gridbox','표준점검항목 List Grid','8'); 

/**  2017-10-16 장효성 추가*/
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovSerialList') ,'gridbox','순환자재 LOV','8');
 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'partStkSerialList') ,'gridbox','부품-상세-시리얼 (목록)','8');

/**  2017-10-17 이근환 추가*/
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'assetReportLccEquipList') ,'gridbox','설비자산 - report - 설비LCC분석 - 고장TOP(설비)','10'); 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'assetReportLccEquipDetailList') ,'gridbox','설비자산 - report - 설비LCC분석 - 고장TOP(설비) - 상세 리스트','10'); 

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'assetReportLccLocList') ,'gridbox','설비자산 - report - 설비LCC분석 - 고장TOP(위치)','10'); 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.nextval , (select aa.page_id from tapage aa where aa.file_name = 'assetReportLccLocDetailList') ,'gridbox','설비자산 - report - 설비LCC분석 - 고장TOP(위치) - 상세 리스트','10'); 


/** 2017-10-18 차한결 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'commRevHistList') ,'gridbox','개정 변경이력 목록','4');
 
  /** 2017-10-18 노정현 추가  */
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListPmRplPartSerialList') ,'gridbox','Work Order Part Serial List','5');
 
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListCmRplPartSerialList') ,'gridbox','Work Order Part Serial List','5');
 
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListBmRplPartSerialList') ,'gridbox','Work Order Part Serial List','5');
 
 /** 2017-10-19 장효성 추가  */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'partIssWoItemList') ,'gridbox','부품- 부품출고 상세-순환품 관리','8');
 
 /** 2017-10-20 김영주 추가  */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovStdCheckPointList') ,'gridbox','표준점검항목 팝업','8');

 /** 2017-10-24 김영주 추가  */
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmListDInsPointList') ,'gridbox','','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiDInsList') ,'gridbox','일상점검목록 List Grid','8'); 

 /**2017-10-24 김정우 */
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workPmStdCalibValLov') ,'gridbox','교정표준값 AC 리스트','10'); 
 
 /**2017-10-24 장효성 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdList') ,'gridbox','장애보고 List','8');


INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdDocList') ,'gridbox','장애보고 List-첨부파일','8'); 
 
  /** 2017-10-25 김영주 추가  */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiDInsPointList') ,'gridbox','','10'); 

  /** 2017-11-01 이규선 추가  */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maStdDocLibList') ,'gridbox','','10'); 


 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workFinsList') ,'gridbox','','10'); 


 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workFinsEquipList') ,'gridbox','','10');

 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maFinsDocLibList') ,'gridbox','','10'); 

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'lovStdWrkPointList') ,'gridbox','','10'); 

 /**2017-11-6 장효성 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqFreqDocList') ,'gridbox','','10');

 /**2017-11-8 장효성 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maEqBlockDocList') ,'gridbox','','10');

 /**2017-11-10 이규선 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workFinsExList') ,'gridbox','','10');

/**2017-11-10 장효성 KAC 추가 */

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdSafetyList') ,'gridbox','','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdSafetyUsrList') ,'gridbox','','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacBdSafetyDocList') ,'gridbox','','10');

/**2017-11-13 이규선 KAC 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMnginsList') ,'gridbox','','10');

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workMnginsEquipList') ,'gridbox','','10');


/**2017-11-16 장효성 KAC 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseList') ,'gridbox','','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseContList') ,'gridbox','','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseChildList') ,'gridbox','','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseCertiList') ,'gridbox','','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseEqList') ,'gridbox','','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseManualList') ,'gridbox','','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCourseManualDocList') ,'gridbox','','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovEduCourseList') ,'gridbox','','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovEduCourseCertList') ,'gridbox','','10');

/**2017-11-16 이규선 KAC 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maMnginsDocLibList') ,'gridbox','','10');

  /** 2017-11-17 차한결 추가 KAC*/
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmPmtaskPointList') ,'gridbox','예방업무적용 목록','4'); 

/** 2017-11-21 차한결 KAC 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'assetAirportList') ,'gridbox','공항현황 목록','10');
 
 /** 2017-11-23 이규선 KAC 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduYearPlanHdrList') ,'gridbox','교육훈련계획 목록','10');
 
 
 /** 2017-11-23 장효성 KAC 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngProfList') ,'gridbox','','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovEduDeptList') ,'gridbox','','10');

 /** 2017-11-24 이규선 KAC 추가 */
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduYearPlanCrsList') ,'gridbox','교육훈련시기 목록','10');
 
 
  /** 2017-11-24 장효성 KAC 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngDeptList') ,'gridbox','','10');

 /**2017-11-27 이규선 KAC 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduYearPlanDocList') ,'gridbox','','10');

/** 2017-11-27 차한결 KAC 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduHistList') ,'gridbox','교육훈련기록 목록','10');
 
  
/** 2017-11-27 장효성 KAC 추가 */ 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngTchList') ,'gridbox','','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngTchInfoList') ,'gridbox','','10');
 
 /** 2017-11-28 차한결 KAC 추가 */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduHistUsrworkList') ,'gridbox','업무이력 목록','4');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduHistUsrplanList') ,'gridbox','교육 목록','4'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduHistUsrcertList') ,'gridbox','자격 목록','4');
 
 /** 2017-11-29 차한결 KAC 추가 */ 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduHistUsrcertHistList') ,'gridbox','자격발급이력 목록','4');  
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduHistDocLibList') ,'gridbox','교육훈련 첨부문서 목록','10');
 
   /** 2017-11-29 장효성 KAC 추가 */
 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovEduMngTchList') ,'gridbox','','10');

 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanBasicList') ,'gridbox','','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanBasicDocList') ,'gridbox','','10');


INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanRoutineList') ,'gridbox','','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanRoutineDocList') ,'gridbox','','10');
 


   /** 2017-12-01 장효성 KAC 추가 */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrevalJobList') ,'gridbox','','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrevalJobPracList') ,'gridbox','','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrevalJobDocList') ,'gridbox','','10');

  /** 2017-12-01 차한결KAC */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduTrplanJobList') ,'gridbox','직무교육훈련 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduTrplanJobSchedList') ,'gridbox','직무교육훈련 일정 목록','4'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduTrplanJobSchedPlanList') ,'gridbox','직무교육훈련 교과목 목록','4'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduTrplanJobDocLibList') ,'gridbox','직무교육훈련 첨부문서 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmPmtaskCdList') ,'gridbox','고장코드 목록','4');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'rcmFmeaCdList') ,'gridbox','고장코드 설정 목록','4');
 
 /**  2017-12-08 차한결 KAC */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoDayRptPmList') ,'gridbox','업무일지 예방작업 목록','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'lovPmiRstList') ,'gridbox','업무일지 예방작업 PM 추가팝업','10');
 
 /**  2017-12-12 차한결 KAC */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduMngCertList') ,'gridbox','자격증관리 목록','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduMngCertHistList') ,'gridbox','자격증관리 이력 목록','4');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduMngCertDocLibList') ,'gridbox','자격증관리 첨부문서 목록','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduMngCertIssueDocLibList') ,'gridbox','자격증관리 발급 첨부문서 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduMngCertStopDocLibList') ,'gridbox','자격증관리 정지 첨부문서 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'eduMngCertCancelDocLibList') ,'gridbox','자격증관리 취소 첨부문서 목록','10');
 
 /**  2017-12-13 장효성 KAC */
 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacPmkpiSmsList') ,'gridbox','SMSKPI지표 목록','10');
 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacPmkpiSmsList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SEARCH' ),'FILTER','검색','100','Y','N','Y','N','SEARCH','BUTTON');
INSERT INTO TAPGBTN (pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacPmkpiSmsList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'COLSETTING' ),'FILTER','화면설정','110','Y','N','Y','N','SETTING','BUTTON');
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacPmkpiSmsList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'EXCEL' ),'LIST','EXCEL','400','Y','Y','Y','N','EXCEL','BUTTON'); 
INSERT INTO TAPGBTN(pgbtn_id, page_id, button_id, button_loc, REMARK, ord_no, is_use, is_chkauth, is_basic, is_set_group, key_no, key_type) 
VALUES(sqapgbtn_id.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'kacPmkpiSmsList') ,(SELECT aa.button_id FROM TABUTTON aa WHERE aa.button_no = 'SETTING' ),'LIST','Setting','500','Y','Y','Y','N','SETTING','BUTTON');

/**  2017-12-15 차한결 KAC */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'mgrPttList') ,'gridbox','파티션관리 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'mgrPttSubList') ,'gridbox','파티션관리 테이블 목록','4'); 
 
 
  /**  2017-12-19 장효성 KAC */

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovChargList') ,'gridbox','lovCharg LOV','10');
 
  /** 2018-01-03 차한결KAC*/
 INSERT INTO TAPGPAGE (PGPAGE_ID, PAGE_ID, C_PAGE_ID, ORD_NO, IS_USE, KEY_TYPE, KEY_NO) 
VALUES( sqapgpage_id.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maUsrGrpDetail') ,(SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maUsrGrpAndroidAuthList') ,'20','Y','TAB','maUsrGrpAndroidAuthList');


/** 2018-01-05 장효성KAC*/

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetAirportRwyList') ,'gridbox','항공등화시설','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetAirportSafetyList') ,'gridbox','항행안전무선시설','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'assetAirportSerList') ,'gridbox','항공정보통신시설','10');

/** 2018-01-12 김영완 KAC */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovEduCourseTypeList') ,'gridbox','교육종류 팝업','10'); 

/** 2018-01-12 노정현 KAC */


 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'invtChargerList') ,'gridbox','감독관 목록','4'); 
 
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'invtSchedList') ,'gridbox','추진일정 목록','4'); 

 
/** 2018-01-17 차한결 KAC */ 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workPmListFInsList') ,'gridbox','비행점검 목록','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workCalPmFInsYearList') ,'gridbox','비행점검일정관리(연간) 목록','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workCalPmFInsMonthList') ,'gridbox','비행점검일정관리(월간) 목록','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workCalPmFInsPeriodList') ,'gridbox','비행점검일정관리(기간) 목록','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workPmiFInsList') ,'gridbox','비행점검결과기록/확인 목록','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoDayRptFInsList') ,'gridbox','비행점검업무일지 목록','10');

 

/** 2018-01-17 장효성 KAC */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'orgEmpWrkspcList') ,'gridbox','사원별전문분야 목록','10');
 
 /** 2018-01-18 장효성 KAC */
 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'orgWrkgrpList') ,'gridbox','작업그룹관리 목록','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovWrkgrpList') ,'gridbox','','10');

/** 2018-01-23 김영완 KAC */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduUserPlanList') ,'gridbox','개인별훈련계획 목록','10');


/** 2018-01-24 장효성 KAC */

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaYFinsList') ,'gridbox','연간비행검사 목록','10');
 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaMFinsList') ,'gridbox','월간비행검사 목록','10');
 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'reqQnaWFinsList') ,'gridbox','주간비행검사 목록','10');
 
/** 2018-01-25 김영완 KAC */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduUserPlanContList') ,'gridbox','개인별훈련교과목 목록','5');

/** 2018-01-29 김영완 KAC */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduUserWorkList') ,'gridbox','개인별근무표 목록','5');

/** 2018-01-30 김영완 KAC */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduCertList') ,'gridbox','자격증목록 목록','5');

/** 2018-02-01 김영완 KAC */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduUserWorkDailyList') ,'gridbox','개인별근무표일정 목록','7');

/** 2018-02-05 차한결 KAC */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workPmListFuncInsList') ,'gridbox','성능확인점검 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workCalPmFuncInsYearList') ,'gridbox','성능확인점검일정관리(연간) 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workCalPmFuncInsMonthList') ,'gridbox','성능확인점검일정관리(월간) 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workCalPmFuncInsPeriodList') ,'gridbox','성능확인점검일정관리(기간) 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workPmiFuncInsList') ,'gridbox','성능확인점검결과기록/확인 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoDayRptFuncInsList') ,'gridbox','성능확인점검업무일지 목록','10'); 
 
 
/** 2018-02-06 장효성 KAC */ 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngList') ,'gridbox','관리검사일정계획 목록','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngFieldList') ,'gridbox','관리검사일정계획 목록','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngErList') ,'gridbox','관리검사일정계획 목록','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngBestList') ,'gridbox','관리검사일정계획 수범사례 목록','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngDocLibList') ,'gridbox','관리검사일정계획 목록','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngFieldDocLibList') ,'gridbox','관리검사일정계획-현장- 목록','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngErDocLibList') ,'gridbox','관리검사일정계획-지적사항- 목록','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngBestDocLibList') ,'gridbox','관리검사일정계획-수범사례-목록','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngFieldMng') ,'gridbox','현장진행상태 목록','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngPerList') ,'gridbox','성능검사 목록','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovMnginsList') ,'gridbox','관리검사명 목록','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngFieldMngDocLibList') ,'gridbox','첨부파일 목록','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workMngErMng') ,'gridbox','지적사항상태 목록','10');
 
 
 /** 2018-02-09 장효성 KAC */
 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maPmMstrPopup') ,'gridbox','특별점검일 목록','10');
 
 
  /** 2018-02-12 장효성 KAC */
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'partStkRecList') ,'gridbox','재활용자재 목록','10');
 
/** 2018-02-13 차한결 KAC */
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workPmListRadioInsList') ,'gridbox','무선국점검 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workCalPmRadioInsYearList') ,'gridbox','무선국점검일정관리(연간) 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workCalPmRadioInsMonthList') ,'gridbox','무선국점검일정관리(월간) 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workCalPmRadioInsPeriodList') ,'gridbox','무선국점검일정관리(기간) 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'workPmiRadioInsList') ,'gridbox','무선국점검결과기록/확인 목록','10'); 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'maWoDayRptRadioInsList') ,'gridbox','무선국점검업무일지 목록','10');
 
/** 2018-02-20 김영완 KAC */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrplanJobTchList') ,'gridbox','직무교육 교관 목록','3');


 /** 2018-02-21 장효성 KAC */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workListRecList') ,'gridbox','투입부품-재활용자재 목록','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovPtsernrList') ,'gridbox','투입부품-시리얼 목록','10');
 
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'radioIntrList') ,'gridbox','전파혼신보고 목록','10');
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'radioIntrInsList') ,'gridbox','전파혼신보고 목록','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'radioIntrReqList') ,'gridbox','전파혼신보고 목록','10');
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'radioIntrDocLibList') ,'gridbox','전파혼신보고 첨부파일목록','10');
 
/** 2018-02-21 김영완 KAC */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovEduMngProfList') ,'gridbox','','10');

/** 2018-02-22 김영완 KAC */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovEhrdEduUserList') ,'gridbox','','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovEduUserPlanList') ,'gridbox','','10');
/** 2018-02-22 장효성 KAC */

 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'workPmiFuncUserList') ,'gridbox','성능확인점검담당자 목록','10');

 
  INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStdWorkDocLibList') ,'gridbox','점검 및 정비 절차 목록','10');

/** 2018-02-23 김영완 KAC */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovEduTrplanJobList') ,'gridbox','','10');

/** 2018-02-25 장효성 KAC */
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStdWorkDocLibList') ,'gridbox','점검 및 정비 절차 목록','10');
 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStWrkInsPrcList') ,'gridbox','표준항목-점검절차 목록','10');
 
 INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
 VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maStWrkInsPrcDocLibList') ,'gridbox','표준항목-점검절차 목록','10');
 
/** 2018-03-01 김영완 KAC */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrainRecordList') ,'gridbox','교육훈련기록부 목록','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrainRecordCrsList') ,'gridbox','교육훈련기록부 목록','10');
 
/** 2018-03-02 김영완 KAC */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrainRecordCertList') ,'gridbox','교육훈련기록부 자격 목록','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduTrainRecordWorkList') ,'gridbox','교육훈련기록부 업무이력 목록','10');
 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'eduMngCourseList') ,'gridbox','교과목관리 목록','10');

INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovEduMngCourseList') ,'gridbox','교과목관리 목록','5');

/** 2018-03-07 김영완 KAC */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovEduTrainRecordList') ,'gridbox','개인별자격근무이력','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovEduTrainRecordList') ,'certgridbox','개인별자격근무이력','5');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovEduTrainRecordList') ,'workgridbox','개인별자격근무이력','5');
/** 2018-03-08 김영완 KAC */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptRInsPmList') ,'gridbox','성능점검일지결재-PM List','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptFuncInsPmList') ,'gridbox','성능확인점검업무일지-PM List','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptFInsPmList') ,'gridbox','비행검사관련결재-PM List','10');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoDayRptRadioInsPmList') ,'gridbox','무선국점검업무일지-PM List','10');

UPDATE TAPGGRID SET HEIGHT = '5' 
WHERE PAGE_ID = (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maDbList')
AND GRID_OBJ_ID = 'gridbox';
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maDbList') ,'gridbox2','Dashboard List2','5'); 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maDbList') ,'gridbox3','Dashboard List3','5'); 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maDbList') ,'gridbox4','Dashboard List4','5'); 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maDbList') ,'gridbox5','Dashboard List5','5'); 
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT)
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maDbList') ,'gridbox6','Dashboard List6','5'); 

/** 2018-03-14 차한결 KAC*/
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'appReqPrcLineList') ,'gridbox','결제요청내역 결제선 목록','4');
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM tapage aa WHERE aa.file_name = 'appReqPrcList') ,'gridbox','결제요청내역 목록','10');

/** 2018-03-15 장효성 KAC*/
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'lovEduTrainRecordList') ,'wrkgrpgridbox','개인별자격근무이력','5');
UPDATE TAPGGRID SET
height='15'
WHERE page_id= (SELECT aa.page_id FROM TAPAGE aa WHERE file_name='lovEduTrainRecordList') 
AND grid_obj_id='gridbox';

/** 2018-03-19 김영완 KAC */
INSERT INTO TAPGGRID (PGGRID_ID, PAGE_ID, GRID_OBJ_ID, DESCRIPTION, HEIGHT) 
VALUES( sqaPGGRID_ID.NEXTVAL , (SELECT aa.page_id FROM TAPAGE aa WHERE aa.file_name = 'maWoPtHistDateList') ,'gridbox','출고이력','5');
