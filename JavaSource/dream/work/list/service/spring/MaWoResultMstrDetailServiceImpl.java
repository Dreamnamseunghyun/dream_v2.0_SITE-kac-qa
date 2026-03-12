package dream.work.list.service.spring;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import common.bean.MwareConfig;
import common.bean.User;
import common.util.DateUtil;
import common.util.QueryBuffer;
import dream.doc.img.dao.MaDocImgDetailDAO;
import dream.pers.appreq.dto.AppReqDetailDTO;
import dream.req.work.dto.MaWoReqCommonDTO;
import dream.req.work.dto.MaWoReqResDetailDTO;
import dream.req.work.service.MaWoReqResDetailService;
import dream.work.list.dao.MaWoResultMstrDetailDAO;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.list.dto.MaWoResultMstrDetailDTO;
import dream.work.list.dto.MaWoResultPmCalDTO;
import dream.work.list.service.MaWoResultMstrDetailService;
import dream.work.pm.list.dao.MaPmMstrDetailDAO;
import dream.work.pm.list.dto.MaPmMstrDetailDTO;
import enhance.ottogi.mawo.woresult.dto.MaWoResultFailDetailDTO;
import intf.kac.app.service.IntfAppService;

/**
 * 작업결과- 상세 serviceimpl 
 * @author  kim21017
 * @version $Id: MaWoResultMstrDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maWoResultMstrDetailServiceTarget"
 * @spring.txbn id="maWoResultMstrDetailService"
 * @spring.property name="maWoResultMstrDetailDAO" ref="maWoResultMstrDetailDAO"
 * @spring.property name="maPmMstrDetailDAO" ref="maPmMstrDetailDAO"
 * @spring.property name="maDocImgDetailDAO" ref="maDocImgDetailDAO"
 * @spring.property name="maWoReqResDetailService" ref="maWoReqResDetailService"
 * @spring.property name="intfAppService" ref="intfAppService"
 */
public class MaWoResultMstrDetailServiceImpl implements MaWoResultMstrDetailService 
{
    private MaWoResultMstrDetailDAO maWoResultMstrDetailDAO = null;
    private MaDocImgDetailDAO maDocImgDetailDAO = null;
    private MaPmMstrDetailDAO maPmMstrDetailDAO = null;
    private MaWoReqResDetailService maWoReqResDetailService = null;
    private IntfAppService intfAppService = null;
    
    public IntfAppService getIntfAppService()
    {
        return intfAppService;
    }

    public void setIntfAppService(IntfAppService intfAppService)
    {
        this.intfAppService = intfAppService;
    }

    public MaWoReqResDetailService getMaWoReqResDetailService() {
		return maWoReqResDetailService;
	}

	public void setMaWoReqResDetailService(MaWoReqResDetailService maWoReqResDetailService) {
		this.maWoReqResDetailService = maWoReqResDetailService;
	}

	public MaPmMstrDetailDAO getMaPmMstrDetailDAO() {
		return maPmMstrDetailDAO;
	}

	public void setMaPmMstrDetailDAO(MaPmMstrDetailDAO maPmMstrDetailDAO) {
		this.maPmMstrDetailDAO = maPmMstrDetailDAO;
	}

	public MaDocImgDetailDAO getMaDocImgDetailDAO() {
		return maDocImgDetailDAO;
	}

	public void setMaDocImgDetailDAO(MaDocImgDetailDAO maDocImgDetailDAO) {
		this.maDocImgDetailDAO = maDocImgDetailDAO;
	}

	public MaWoResultMstrDetailDAO getMaWoResultMstrDetailDAO() {
		return maWoResultMstrDetailDAO;
	}

	public void setMaWoResultMstrDetailDAO(MaWoResultMstrDetailDAO maWoResultMstrDetailDAO) {
		this.maWoResultMstrDetailDAO = maWoResultMstrDetailDAO;
	}

	public MaWoResultMstrDetailDTO findDetail(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO)throws Exception
    {

        return maWoResultMstrDetailDAO.findDetail(maWoResultMstrCommonDTO);
    }
	public MaWoResultFailDetailDTO findFailDetail(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO)throws Exception
    {
		
        return maWoResultMstrDetailDAO.findFailDetail(maWoResultMstrCommonDTO);
    }
	public MaWoResultPmCalDTO findCalDetail(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO)throws Exception
    {
		
        return maWoResultMstrDetailDAO.findCalDetail(maWoResultMstrCommonDTO);
    }
	
	public int insertDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO) throws Exception
    {        
        //요청번호가 있으면 Req에서 생성한 Work Order, TAWOREQRES 생성 
        if(!"".equals(maWoResultMstrCommonDTO.getWoReqId()))
        {
        	MaWoReqResDetailDTO maWoReqResDetailDTO = new MaWoReqResDetailDTO();
        	maWoReqResDetailDTO.setWoReqResId(maWoResultMstrDetailDAO.getNextSequence("SQAWOREQRES_ID"));
        	maWoReqResDetailDTO.setResDate(DateUtil.getDateTime("yyyy-MM-dd"));
        	maWoReqResDetailDTO.setResStatusId("WRK"); //작업중
        	maWoReqResDetailDTO.setDeptId(maWoResultMstrDetailDTO.getDeptId());
        	maWoReqResDetailDTO.setEmpId(maWoResultMstrDetailDTO.getEmpId());
        	maWoReqResDetailDTO.setResponse(maWoResultMstrDetailDTO.getWkOrDesc());
        	maWoReqResDetailDTO.setWkorId(maWoResultMstrDetailDTO.getWkOrId());
        	maWoReqResDetailDTO.setWoreqresMethod("WO");
        	
        	MaWoReqCommonDTO maWoReqCommonDTO = new MaWoReqCommonDTO();
        	maWoReqCommonDTO.setWoReqId(maWoResultMstrCommonDTO.getWoReqId());
        	maWoReqCommonDTO.setCompNo(maWoResultMstrCommonDTO.getCompNo());
        	
        	maWoReqResDetailService.insertDetail(maWoReqResDetailDTO, maWoReqCommonDTO);
        }
        
		maWoResultMstrDetailDAO.insertDetail(maWoResultMstrDetailDTO);
        return maWoResultMstrDetailDAO.create4wp(maWoResultMstrDetailDTO);
    }
	
	public int updateDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) throws Exception
    {        
		maWoResultMstrDetailDAO.updateDetail(maWoResultMstrDetailDTO);
        //점검 더미 데이터 수정 
        
        return maWoResultMstrDetailDAO.create4wp(maWoResultMstrDetailDTO);
    }
	public int updateFailDetail(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO,MaWoResultFailDetailDTO maWoResultFailDetailDTO) throws Exception
    {        
        return maWoResultMstrDetailDAO.updateFailDetail(maWoResultMstrCommonDTO, maWoResultFailDetailDTO);
    }
	public int updateCalDetail(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO,MaWoResultPmCalDTO maWoResultPmCalDTO) throws Exception
    {        
        return maWoResultMstrDetailDAO.updateCalDetail(maWoResultMstrCommonDTO, maWoResultPmCalDTO);
    }
	public int createPoint(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) throws Exception
    {
//		return maWoResultMstrDetailDAO.createPoint(maWoResultMstrDetailDTO);
		return 0;
    }
	public String checkPoint(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO,User user) throws Exception
	{
		return maWoResultMstrDetailDAO.checkPoint(maWoResultMstrDetailDTO,user );
	}
	public int completeDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO, MaWoResultPmCalDTO maWoResultPmCalDTO) throws Exception
    {
		List<Map> partList = maWoResultMstrDetailDAO.findWopartList(maWoResultMstrDetailDTO);
		
		String wopartId;
		String isSerialPart;
		for(Map wopart : partList)
		{
			wopartId = String.valueOf(wopart.get("wopartId"));
			isSerialPart = String.valueOf(wopart.get("isSerialPart"));
			
			String ptisslistId = maWoResultMstrDetailDAO.getNextSequence("SQAPTISSLIST_ID");
			//정상출고내역 데이터
			maWoResultMstrDetailDAO.insertPtIssList(maWoResultMstrDetailDTO, wopartId, ptisslistId);
			
			//Serial 자재인경우는 재활용 자재 재활용과 재활용이 아닌경우로 나눠서 입력.
			if("Y".equals(isSerialPart))
			{
				//시리얼 재활용 자재를 재활용 출고 테이블에 입력
				maWoResultMstrDetailDAO.insertSerialRecPtIss(maWoResultMstrDetailDTO, wopartId, ptisslistId);
				//시리얼 재활용 자재를 제외한 시리얼 자재를 시리얼 출고 테이블에 입력 
				maWoResultMstrDetailDAO.insertPtissSerialList(maWoResultMstrDetailDTO, wopartId, ptisslistId);
			}

			//재활용자재 데이터
			maWoResultMstrDetailDAO.insertPtIssRecList(maWoResultMstrDetailDTO, wopartId, ptisslistId);
			
		}
		
		//Serial자재가 부착된 경우 5년후 탈거 W/O 생성 
		maWoResultMstrDetailDAO.create5YearsWo(maWoResultMstrDetailDTO);
		
		//WOPART의 자재를  최신 단가로 수정, PTISSLIST_ID 수정
		maWoResultMstrDetailDAO.updatePrice(maWoResultMstrDetailDTO);
		
		//만약에 부품이 수리순환품이고 수리순환품자동으로 셋팅을 해 두면 진행.
		if("Y".equals(MwareConfig.getIsPartsRecycleType())){ 
			//순환부품의 경우 고장수리 테이블 데이터 생성 (Serial 자재가 아닌 경우만)
//			maWoResultMstrDetailDAO.createPtRepairList(maWoResultMstrDetailDTO);
		}	
		//Serial 자재인 경우 고장수리 테이블 데이터 생성 
		maWoResultMstrDetailDAO.createSerialPtRepairList(maWoResultMstrDetailDTO);
				
		//In Serial Equipment 를  운영상태(eq_status : R)로 수정   --> In Serial은 출고쪽에서 변경하는걸로..
//		maWoResultMstrDetailDAO.updateInEquip(maWoResultMstrDetailDTO);
		//투입 in_Serial Equipment의 p_equip_id 세팅
		maWoResultMstrDetailDAO.updatePequip(maWoResultMstrDetailDTO);
		//Out Serial Equipment를 수리대기설비( eq_status :P)로 수정
		maWoResultMstrDetailDAO.updateOutEquip(maWoResultMstrDetailDTO);
		
		//출고이력 테이블 데이터 생성
//		maWoResultMstrDetailDAO.insertPtIssHist(maWoResultMstrDetailDTO);
		//PtIssList id 얻기
//		String[] issLists = maWoResultMstrDetailDAO.getPtIssListIds(maWoResultMstrDetailDTO);
//		if(issLists!=null&&issLists.length>0){
//			for(String id:issLists){
//				//SP_PT_OUTSTOCK 스케쥴러 실행
//				maWoResultMstrDetailDAO.execSP_PT_OUTSTOCK(maWoResultMstrDetailDTO,id);
//			}
//    	}
		//고장수리 테이블 데이터 생성
//		maWoResultMstrDetailDAO.insertPtRepair(maWoResultMstrDetailDTO);
		//작업자재 테이블 reapir id 수정
//		maWoResultMstrDetailDAO.updatePtRepairId(maWoResultMstrDetailDTO);
		//구성자재 업데이트
		maWoResultMstrDetailDAO.updateEqPart(maWoResultMstrDetailDTO);
		//이상점검 정상 업데이트
		maWoResultMstrDetailDAO.updateBdPoint(maWoResultMstrDetailDTO);
		//이상점검 더미 정상 업데이트
		maWoResultMstrDetailDAO.updateNgBdPoint(maWoResultMstrDetailDTO);
		//완료상태로 변경
        maWoResultMstrDetailDAO.completeDetail(maWoResultMstrDetailDTO);
        //점검 더미 데이터 수정 
        maWoResultMstrDetailDAO.create4wp(maWoResultMstrDetailDTO);
        
        if("PM".equals(maWoResultMstrDetailDTO.getWoTypeId().substring(0, 2))){
			//TAPMSCHED 변경
			maWoResultMstrDetailDAO.updatePmSched(maWoResultMstrDetailDTO);
			//점검중에서 최신 3회차 이력만들기
			maWoResultMstrDetailDAO.createPMPointHistory(maWoResultMstrDetailDTO);
			
			if("R".equals(maWoResultPmCalDTO.getCalTypeId())){
				MaPmMstrDetailDTO maPmMstrDetailDTO = new MaPmMstrDetailDTO();
				
				String pmId = maWoResultMstrDetailDAO.findPmId(maWoResultMstrDetailDTO);
				
				maWoResultMstrDetailDAO.updateLastSchDate(pmId, maWoResultMstrDetailDTO.getWkorDate());
				
				maPmMstrDetailDTO.setCompNo(maWoResultMstrDetailDTO.getCompNo());
				maPmMstrDetailDTO.setEnterBy(maWoResultMstrDetailDTO.getEnterBy());
				maPmMstrDetailDTO.setPmId(pmId);
				
//				maPmMstrDetailDAO.deletePmSched(maPmMstrDetailDTO);
				maPmMstrDetailDAO.createPmSchedule(maPmMstrDetailDTO);
				maPmMstrDetailDAO.createWorkOrder(maPmMstrDetailDTO);
			}
		}
        
        //TAEQHISTORY에 data 입력 (FOR WORK ORDER EQUIPMENT)
        maWoResultMstrDetailDAO.insertEqhistory(maWoResultMstrDetailDTO);

        return 0;
    }
	
	public int create4wp(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) throws Exception
    {
	    //점검 더미 데이터 수정 
		return maWoResultMstrDetailDAO.create4wp(maWoResultMstrDetailDTO);
    }
	
	public List getReportView(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) {
		Map<String, Object> reportMap = null;
		List<Map<String, Object>> reportList = new ArrayList<Map<String, Object>>();
		
		List detailList = maWoResultMstrDetailDAO.findReportWoDetail(maWoResultMstrDetailDTO);
     	reportMap = (Map)detailList.get(0);
     	reportMap.put("CRAFT_LIST", maWoResultMstrDetailDAO.findReportWoCraftDetail(maWoResultMstrDetailDTO));
     	reportMap.put("PART_LIST", maWoResultMstrDetailDAO.findReportWoPartDetail(maWoResultMstrDetailDTO));
     	reportMap.put("POINT_LIST", maWoResultMstrDetailDAO.findReportWoPointDetail(maWoResultMstrDetailDTO));
     	reportMap.put("EQ_LIST", maWoResultMstrDetailDAO.findReportWoEqDetail(maWoResultMstrDetailDTO));
     	//DYMOS에서는 작업필수 점검항목을 표시하지않음
//     	reportMap.put("STPOINT_LIST", maWoResultMstrDetailDAO.findReportWoStPointDetail(maWoResultMstrDetailDTO));
        
     	reportList.add((Map)reportMap);

	     return reportList;
	}
	public List getPmGnlReportView(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) {
        Map<String, Object> reportMap = null;
        List<Map<String, Object>> reportList = new ArrayList<Map<String, Object>>();
        
        List detailList = maWoResultMstrDetailDAO.findPmGnlReportWoDetail(maWoResultMstrDetailDTO);
        reportMap = (Map)detailList.get(0);
        reportMap.put("CALIB_STD_EQ_LIST", maWoResultMstrDetailDAO.findReportWoCalibStdEqDetail(maWoResultMstrDetailDTO));
        reportMap.put("CALIB_GNL_VALUE_LIST", maWoResultMstrDetailDAO.findReportWoCalibGnlValueDetail(maWoResultMstrDetailDTO));
        //DYMOS에서는 작업필수 점검항목을 표시하지않음
//      reportMap.put("STPOINT_LIST", maWoResultMstrDetailDAO.findReportWoStPointDetail(maWoResultMstrDetailDTO));
        
        reportList.add((Map)reportMap);

         return reportList;
    }
	public List getPmPrsReportView(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) {
        Map<String, Object> reportMap = null;
        List<Map<String, Object>> reportList = new ArrayList<Map<String, Object>>();
        
        List detailList = maWoResultMstrDetailDAO.findPmPrsReportWoDetail(maWoResultMstrDetailDTO);
        reportMap = (Map)detailList.get(0);
        reportMap.put("CALIB_STD_EQ_LIST", maWoResultMstrDetailDAO.findReportWoCalibStdEqDetail(maWoResultMstrDetailDTO));
        reportMap.put("CALIB_GNL_VALUE_LIST", maWoResultMstrDetailDAO.findReportWoCalibGnlValueDetail(maWoResultMstrDetailDTO));
        //DYMOS에서는 작업필수 점검항목을 표시하지않음
//      reportMap.put("STPOINT_LIST", maWoResultMstrDetailDAO.findReportWoStPointDetail(maWoResultMstrDetailDTO));
        
        reportList.add((Map)reportMap);

         return reportList;
    }
	public List getPmSclReportView(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) {
        Map<String, Object> reportMap = null;
        List<Map<String, Object>> reportList = new ArrayList<Map<String, Object>>();
        
        List detailList = maWoResultMstrDetailDAO.findPmSclReportWoDetail(maWoResultMstrDetailDTO);
        reportMap = (Map)detailList.get(0);
        reportMap.put("CALIB_STD_EQ_LIST", maWoResultMstrDetailDAO.findReportWoCalibStdEqDetail(maWoResultMstrDetailDTO));
        List calibSclValueList = maWoResultMstrDetailDAO.findReportWoCalibSclValueDetail(maWoResultMstrDetailDTO);
        reportMap.putAll((Map)calibSclValueList.get(0));
        //DYMOS에서는 작업필수 점검항목을 표시하지않음
//      reportMap.put("STPOINT_LIST", maWoResultMstrDetailDAO.findReportWoStPointDetail(maWoResultMstrDetailDTO));
        
        reportList.add((Map)reportMap);

         return reportList;
    }

	public int findSerialCount(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) {
		// TODO Auto-generated method stub
		
		int serialPartCnt = maWoResultMstrDetailDAO.checkIsSerialPart(maWoResultMstrDetailDTO);
		
		//Serial Parts가 있다면...Serial 갯수 채크 아니면 그냥 0 리턴 (즉, Serial Parts가 아닌 경우 완료로 통과)
		if(serialPartCnt > 0)
			return maWoResultMstrDetailDAO.findSerialCount(maWoResultMstrDetailDTO);
		else return 0;
	}

	@Override
	public void updateStatus(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) {
		maWoResultMstrDetailDAO.updateStatus(maWoResultMstrDetailDTO);
	}
	
	public int recCount(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO) 
	{
		List<Map> partId =maWoResultMstrDetailDAO.findWopartList(maWoResultMstrDetailDTO);
		int rtnValue=0;
		String wopartId;
		
		for(Map wopart : partId)
		{
			wopartId = String.valueOf(wopart.get("wopartId"));
			rtnValue=rtnValue+maWoResultMstrDetailDAO.recCount(maWoResultMstrDetailDTO,wopartId);
		}
		if(rtnValue>0)
			return 0;
		else return 1;
	}

	@Override
	public void appProcess(AppReqDetailDTO appReqDetailDTO)
	{
        /**
         * apprStatus : W(작성중), R(결재요청), P(결재진행), C(결재완료), D(결재반려)
         * woStatus : P(작업계획), R(작업진행), C(작업완료),
         * 			  PR(작업계획 결재요청), PP(작업계획 결재진행), PC(작업계획 결재완료), PD(작업계획 결재반려),
         * 			  RR(작업진행 결재요청), RP(작업진행 결재진행), RC(작업진행 결재완료), RD(작업진행 결재반려)
         * objectId : KEY ID
         */
		String apprType = appReqDetailDTO.getApprType();
		String apprStat = appReqDetailDTO.getApprStatus();
		String addWord = "";
		
		if ("WOPRPL".equals(apprType)||"WOPESP".equals(apprType)||"WOPBSP".equals(apprType)||"WOPETC".equals(apprType)) {
			addWord = "P";
		} else if("WORRPL".equals(apprType)||"WORESP".equals(apprType)||"WORBSP".equals(apprType)||"WORETC".equals(apprType)){
			addWord = "R";
		}
		
		String newStat = "";
		if (!"".equals(addWord) && addWord != null && !"W".equals(apprStat)) {
			newStat = addWord + apprStat;
			
			if ("PC".equals(newStat)) {
				appReqDetailDTO.setApprStatus("R");
			} else if ("RC".equals(newStat)){
				appReqDetailDTO.setApprStatus("C");
				
				MaWoResultMstrDetailDTO maWoResultMstrDetailDTO = maWoResultMstrDetailDAO.findApprWorkOrder(appReqDetailDTO.getObjectId());
				MaWoResultPmCalDTO maWoResultPmCalDTO = maWoResultMstrDetailDAO.findApprWorkOrderCal(appReqDetailDTO.getObjectId());
				
				try {
					completeDetail(maWoResultMstrDetailDTO, maWoResultPmCalDTO);
				} catch (Exception e) {
					e.printStackTrace();
				}
			} else {
				appReqDetailDTO.setApprStatus(newStat);
			}
			maWoResultMstrDetailDAO.setStatus(appReqDetailDTO);
		}
	}
	
	public void sendWoResultMstrDetailEmail() throws Exception
    {
        String[] arrWkorId = maWoResultMstrDetailDAO.findWkorIds();
        for(int i=0; i<arrWkorId.length; i++) 
        {
        	String recUserId = "";
            String[] receiveMailArr = maWoResultMstrDetailDAO.findMailLocUserMailList(arrWkorId[i]);
            
            // 받는사람 전체전송. 전자결재에서 한명이라도 없을경우 전체 에러 리턴함.
//            for(int j = 0; j<receiveMailArr.length; j++) 
//            {
//            	if(j == 0) recUserId = receiveMailArr[j];
//            	else recUserId += '^' + receiveMailArr[j];
//            }
            
            if(receiveMailArr.length > 0) 
            {
            	for(int j = 0; j<receiveMailArr.length; j++) 
                {
            		List<Map<String, Object>> allTitleSender = maWoResultMstrDetailDAO.findTitleSender(arrWkorId[i]);
                    
                    String title = String.valueOf(allTitleSender.get(0).get("TITLE"));
                    String sender = String.valueOf(allTitleSender.get(0).get("SENDER"));
//                    String contents = setMailFormatWoResMstrDetail(arrWkorId[i]);
                    String contents = setMailFormatWoResMstrDetailNoHtml(arrWkorId[i]);
                    
                    intfAppService.sendMail(sender, receiveMailArr[j], title, contents, "0");
                }
            }
        }
    } 
    public String setMailFormatWoResMstrDetail(String wkorId)
    {
        QueryBuffer contents = new QueryBuffer();
        
        contents.append("<html><head></head><table width='100%'><tr><td width='100%'>");
        contents.append("<table width='100%' style='font-family:'맑은 고딕','Malgun Gothic','돋움',Dotum,Arial,Helvetica,sans-serif; font-size:12px; margin:6px auto; border-collapse:collapse; border:1px solid #ccc;'>");
        contents.append("<tbody>");
        
        List detailInfo = maWoResultMstrDetailDAO.selectMaWoResultMstrDetail(wkorId);
            
        for (int j=0; j<detailInfo.size(); j++){
            Map map = (Map) detailInfo.get(j);
            Set key = map.keySet();
            
            for(Iterator it = key.iterator(); it.hasNext();)
            {
                String keyName = (String)it.next();
                String valueName = String.valueOf(map.get(keyName));

                if("EQUIPDESC".equals(keyName)) {
                    contents.append("<tr height='22'>");
                    contents.append("<td height='22' align='center' style='background-color:#eee; font-weight:bold; font-size:11; padding:6px 6px; border-collapse:collapse; border:1px solid #ccc;'>");
                    contents.append("시설명");
                    contents.append("</td>");
                    contents.append("<td align='left' style='font-size:11; padding:6px 6px; border-collapse:collapse; border:1px solid #ccc;'>");
                    contents.append(valueName);
                    contents.append("</td>");
                } else if("WKORDATE".equals(keyName)){
                    contents.append("<td height='22' align='center' style='background-color:#eee; font-weight:bold; font-size:11; padding:6px 6px; border-collapse:collapse; border:1px solid #ccc;'>");
                    contents.append("작업시작일자");
                    contents.append("</td>");
                    contents.append("<td align='left' style='font-size:11; padding:6px 6px; border-collapse:collapse; border:1px solid #ccc;'>");
                    contents.append(valueName);
                    contents.append("</td>");
                } else if("PARTNO".equals(keyName)){
                    contents.append("<td height='22' align='center' style='background-color:#eee; font-weight:bold; font-size:11; padding:6px 6px; border-collapse:collapse; border:1px solid #ccc;'>");
                    contents.append("부품번호");
                    contents.append("</td>");
                    contents.append("<td align='left' style='font-size:11; padding:6px 6px; border-collapse:collapse; border:1px solid #ccc;'>");
                    contents.append(valueName);
                    contents.append("</td>");
                } else if("PARTDESC".equals(keyName)){
                    contents.append("<td height='22' align='center' style='background-color:#eee; font-weight:bold; font-size:11; padding:6px 6px; border-collapse:collapse; border:1px solid #ccc;'>");
                    contents.append("부품명");
                    contents.append("</td>");
                    contents.append("<td align='left' style='font-size:11; padding:6px 6px; border-collapse:collapse; border:1px solid #ccc;'>");
                    contents.append(valueName);
                    contents.append("</td>");
                } else if("USEQTY".equals(keyName)){
                    contents.append("<td height='22' align='center' style='background-color:#eee; font-weight:bold; font-size:11; padding:6px 6px; border-collapse:collapse; border:1px solid #ccc;'>");
                    contents.append("사용수량");
                    contents.append("</td>");
                    contents.append("<td align='left' style='font-size:11; padding:6px 6px; border-collapse:collapse; border:1px solid #ccc;'>");
                    contents.append(valueName);
                    contents.append("</td>");
                } else if("UNITPRICE".equals(keyName)){
                    contents.append("<td height='22' align='center' style='background-color:#eee; font-weight:bold; font-size:11; padding:6px 6px; border-collapse:collapse; border:1px solid #ccc;'>");
                    contents.append("단가");
                    contents.append("</td>");
                    contents.append("<td align='left' style='font-size:11; padding:6px 6px; border-collapse:collapse; border:1px solid #ccc;'>");
                    contents.append(valueName);
                    contents.append("</td>");
                    contents.append("</tr>");
                }
            }
        }
        contents.append("<tbody>");
        contents.append("</TABLE>");
        contents.append("</td></tr>");
        contents.append("</TABLE>");
        contents.append("</html>");
        
        return contents.toString();
    }
    
    public String setMailFormatWoResMstrDetailNoHtml(String wkorId)
    {
        QueryBuffer contents = new QueryBuffer();
        
        List detailInfo = maWoResultMstrDetailDAO.selectMaWoResultMstrDetail(wkorId);
            
        for (int j=0; j<detailInfo.size(); j++){
            Map map = (Map) detailInfo.get(j);
            Set key = map.keySet();
            
            for(Iterator it = key.iterator(); it.hasNext();)
            {
                String keyName = (String)it.next();
                String valueName = String.valueOf(map.get(keyName));

                if("EQUIPDESC".equals(keyName)) {
                    contents.append("시설명 :"+valueName+" / ");
                } else if("WKORDATE".equals(keyName)){
                    contents.append("작업시작일자 :"+valueName+" / ");
                } else if("PARTNO".equals(keyName)){
                    contents.append("부품번호 :"+valueName+" / ");
                } else if("PARTDESC".equals(keyName)){
                    contents.append("부품명 :"+valueName+" / ");
                } else if("USEQTY".equals(keyName)){
                    contents.append("사용수량 :"+valueName+" / ");
                } else if("UNITPRICE".equals(keyName)){
                    contents.append("단가 :"+valueName);
                }
            }
            contents.append("<br>");
        }
        return contents.toString();
    }

	@Override
	public int cancelCompleteDetail(MaWoResultMstrDetailDTO maWoResultMstrDetailDTO, User user) throws Exception {

		return maWoResultMstrDetailDAO.cancelCompleteDetailPoint(maWoResultMstrDetailDTO, user);
	}
}
