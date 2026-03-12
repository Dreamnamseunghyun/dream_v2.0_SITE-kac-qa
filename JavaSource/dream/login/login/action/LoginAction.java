package dream.login.login.action;
import java.util.Calendar;
import java.util.Enumeration;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.Globals;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;

import common.bean.MwareConfig;
import common.bean.User;
import common.config.service.ConfigService;
import common.struts.BaseAction;
import common.struts.NoneAuthAction;
import common.util.CommonUtil;
import common.util.DateUtil;
import common.util.StringUtil;
import dream.login.login.dto.LoginDTO;
import dream.login.login.form.LoginForm;
import dream.login.login.service.LoginService;
import dream.pers.priv.info.dto.MaChangePwDTO;
import dream.pers.priv.info.service.MaChangePwService;

/**
 * Login 처리 Action
 * @author  javaworker
 * @version $Id: LoginAction.java,v 1.2 2013/10/08 00:51:30 pochul2423 Exp $
 * @since   1.0
 * @struts.action path="/index" name="loginForm"
 *                input="/dream/index.jsp" scope="request"
 *                validate="false" 
 * @struts.action-forward name="findUser"
 *                        path="/main.do" redirect="true"
 * @struts.action-forward name="index"
 *                        path="/index.jsp" redirect="false"
 * @struts.action-forward name="logout"
 *                        path="/logout.jsp" redirect="false"   
 * @struts.action-forward name="mainPwChange"
 *                        path="/dream/login/login/mainPwChange.jsp" redirect="false"
 * @struts.action-forward name="resultService"
 *                        path="/common/jsp/resultView.jsp" redirect="false"   
 */
public class LoginAction
        extends NoneAuthAction
{
    /** 로그인 요청 */
    public static final int USER_FIND = 2001;
    /** 비밀번호 변경 요청 */
    public static final int PW_CHANGE = 2002;
    /** 로그아웃 요청 */
    public static final int LOGOUT = 2004;
    /** 윈도우창이 닫히면서 로그아웃 */
    public static final int UNLOAD = 2005;
    /** 인증을 거치지 않고 로긴 할때 사용된다.(id, password 입력하지 않고 링크로 로긴) */
    public static final int NOT_LOGIN_USER = 9554;
    /** 로긴 하지 않고 모듈을 호출한다. */
    public static final int CALL_SERVICE = 3002;
    /**
     * 로그인이 되어있을 때 다시 같은 아이디로 로그인을 시도할 경우
     * 메시지창에서 확인(OK)버튼을 눌렀을 경우 실행 된다. 
     */
    public static final int USER_OK_LOGOUT = 2006;
    /** 로그인 하지 않고 해당 페이지로 foward */
    private static final int CALL_PAGE = 3003;
    /** Main Page cancel */
    public static final int CANCEL = 3004;

    protected ActionForward run(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception
    { 
        // 새로운 session 생성
        HttpSession session = request.getSession();
        LoginForm loginForm = (LoginForm) form;
        
        LoginService loginService = (LoginService) getBean("loginService");
        String forwadName = "index";   // default forward index.jsp
        
        String localeLang = loginForm.getLoginDTO().getLocale();
        
        LoginDTO loginDTO = loginForm.getLoginDTO();
        if("".equals(loginDTO.getPassWord()))
        {
        	loginDTO.setPassWord(loginDTO.getpWord());
        	loginForm.setLoginDTO(loginDTO);
        }
        
        ConfigService configService = (ConfigService) BaseAction.ctx.getBean("configService");
        if(localeLang == null) localeLang = configService.findLanguage();

        setLocale(request, new Locale(localeLang));
        loginForm.getLoginDTO().setLocale(localeLang);
        
    	// 현재 세션으로 이미 로그인 되어 있는지 여부
    	boolean existsLoginUser = false;

        List userInfoList = null;
        String userNo = loginForm.getLoginDTO().getUserNo(); //Login Id

        
        switch(loginForm.getStrutsAction())
        {
            case LoginAction.CALL_SERVICE :
                // Login 하지 않고 특정 서비스를 이용한다.
                callService(loginForm, request);
                forwadName = "resultService";
                break;
            case LoginAction.NOT_LOGIN_USER :

                // 로그인 유저 정보를 조회한다.
                userInfoList = getUserInfo(request, loginForm, false);
                
                //Config 값과 오늘 날짜 (10자리) 조합하여 검색. 안 맞으면 forwadName = "logout" 
                String loginKeyValue = MwareConfig.getLoginkeyvalue();
                Calendar startCalendar = new GregorianCalendar();
                String todayStr = startCalendar.get(Calendar.YEAR)+""+
					              (startCalendar.get(Calendar.MONTH)+1<10?"0"+(startCalendar.get(Calendar.MONTH)+1):startCalendar.get(Calendar.MONTH)+1)+""+
					              (startCalendar.get(Calendar.DATE)<10?"0"+startCalendar.get(Calendar.DATE):startCalendar.get(Calendar.DATE))+"";
                
                String param = loginForm.getUserDTO().getLoginKeyValue();
                
//                System.out.println(userInfoList.size()+"    "+loginKeyValue+"   "+todayStr+"     "+param);

                if (userInfoList.size() > 0)
                {
                    //========================================================
                    // 이미 로그인된 유저인지 체크한다. 
                    // 로그인된 유저라면 강제 로그아웃 시키고 현재 session을 로그인 시킨다.
                    if (loginService.isUsing(userNo))
                    {
                        loginService.isForceLogOut(userNo, session.getId());
                    }
                    else //
                    {
                    	if(!chkCcUserNum(request, userInfoList))
                    	{
                            loginService.unBound(session); 
                            forwadName = "index";
                            // 사용자 수가 초과되었습니다.
                            request.setAttribute("MESSAGE", getMessage(request, "MESSAGE.MSG1000"));
                            break;
                    	}
                    }
                    //========================================================
                    
                    setSession(session,  configService.findLanguage(), userInfoList);
                    forwadName = "findUser";
                }
                break;
            case USER_FIND:
//            	String otpUserNo = loginForm.getLoginDTO().getUserNo();
//            	
//            	if("DEVELOPER".equals(otpUserNo))
//            	{
//            		otpUserNo = "cmmstest";
//            	}
//            	
//            	String strUrl = MwareConfig.getOtpUrl() + "?userid=" + otpUserNo + "&otpnum=" + loginForm.getLoginDTO().getOtpNum();
//            	String otpRtnValue = CommonUtil.urlCallValue(strUrl);
//            	
//            	System.out.println("SECUR OTP : " +otpRtnValue);
//            	
//            	if("success".equals(otpRtnValue))
//            	{
            		// 로그인 인증과 유저정보를 조회한다.
                    userInfoList = getUserInfo(request, loginForm, true);
                    
                    if (userInfoList == null) break;
                    
                    // 로그인 시도 유저ID가 로그인 되어 있는지 체크
                    if(!loginService.isUsing(userNo))
                    {
                    	//
                    	if(!chkCcUserNum(request, userInfoList))
                    	{
                            loginService.unBound(session);
                            forwadName = "index";
                            // 사용자 수가 초과되었습니다.
                            request.setAttribute("MESSAGE", getMessage(request, "MESSAGE.MSG1000"));
                            break;
                    	}
                    	
                    	Map hash = (Map)userInfoList.get(0);
                        String changeNeed = (String)hash.get("CHANGENEED");
                    	
                        //비밀번호 변경이 필요한 상태
                        if("Y".equals(changeNeed))
                        {
                        	forwadName = "mainPwChange";
                        	break;
                        }
                        // 사용중이 아니라면 login 처리한다.
                        setSession(session, loginForm.getLoginDTO().getLocale(), userInfoList);
                        forwadName = "findUser";
                        break;
                    }
                    // 로그인 시도 유저ID가 이미 로그인되어 있다면
                    else
                    {
                        /*
                         * 이미 다른 세션에서  로그인 되어 있는 상태에서 다시 로그인 시도 할때
                         * 사용자에게 로그인 할 것인지 확인 하게 한다.
                         */
                    	request.setAttribute("MESSAGE", "LOGINERROR");
                    	break;
                    }
//            	}
//            	else
//            	{
//            		// OTP 번호 불일치
//            		request.setAttribute("MESSAGE", "FAIL OTP");
//                	break;
//            	}
                /*
                 * 사용자가 중복 로그인을 시도할 때 실행된다.
                 */
                case USER_OK_LOGOUT:
                    userInfoList = getUserInfo(request, loginForm, false);

                    if (userInfoList == null) break;
                    //confirm에서 사용자가 선택에 따라서 실행이 된다.
                    if (userInfoList.size() > 0)
                    {
                        loginService.isForceLogOut(userNo, session.getId());
                        
                        if(!chkCcUserNum(request, userInfoList))
                    	{
                            loginService.unBound(session);
                            forwadName = "index";
                            // 사용자 수가 초과되었습니다.
                            request.setAttribute("MESSAGE", getMessage(request, "MESSAGE.MSG1000"));
                            break;
                    	}
                        
                        setSession(session, loginForm.getLoginDTO().getLocale(), userInfoList);
                        forwadName = "findUser";
       
                        break;
                    }
                    //Login ID가 없을 때 실행된다. 
                    else
                    {
                        // 등록된 User가 아닙니다.
                        request.setAttribute("MESSAGE", getMessage(request, "MESSAGE.MSG0003"));
                    }
                    break;
            case PW_CHANGE:
            	// 로그인 인증과 유저정보를 조회한다.
                userInfoList = getUserInfo(request, loginForm, true);
                if (userInfoList == null) 
                {
                	  forwadName = "mainPwChange";
                	  break;
                }
                	
            	// 로그인 시도 유저ID가 로그인 되어 있는지 체크
                if(!loginService.isUsing(userNo))
                {
            
                	if(!chkCcUserNum(request, userInfoList))
                	{
                        loginService.unBound(session);
                        forwadName = "index";
                        // 사용자 수가 초과되었습니다.
                        request.setAttribute("MESSAGE", getMessage(request, "MESSAGE.MSG1000"));
                        break;
                	}               	 
                	MaChangePwService maChangePwService = (MaChangePwService) getBean("maChangePwService");
                    
                	MaChangePwDTO maChangePwDTO = new MaChangePwDTO();

                    Map hash = (Map)userInfoList.get(0);
                    String userId = String.valueOf(hash.get("USERID"));
                    String compNo = String.valueOf(hash.get("COMPNO"));

                    maChangePwDTO.setCompNo(compNo);
                    maChangePwDTO.setUserId(userId);
                    maChangePwDTO.setNewPw(loginDTO.getNewPassWord());
                    
                 // 8~12자리, 숫자,문자,특수문자 각각 1개 이상 포함
                    String regPt = "^(?=.*[A-Za-z])(?=.*\\d)(?=.*[$@$!%*#?&])[A-Za-z\\d$@$!%*#?&]{8,12}$";
                    MaChangePwDTO compareDTO = maChangePwService.findDetail(maChangePwDTO);
                    
                    // 저장되어있는 기존 비밀번호가 입력한 기존비밀번호와 같은지 비교
                    String oldPw = CommonUtil.aesEncodeString(loginDTO.getPassWord());
                    if(!oldPw.equals(compareDTO.getOldPwTemp())){
                        loginService.unBound(session);
                        forwadName = "mainPwChange";
                        // 사용자 비밀번호와 기존 비밀번호가 다릅니다.
                        request.setAttribute("MESSAGE", getMessage(request, "MESSAGE.MSG0002"));
                        break;
                    }
                    // 새비밀번호와 확인비밀번호가 같은지 비교
                    else if (!loginDTO.getNewPassWord().equals(loginDTO.getValidPassWord())) {
                        loginService.unBound(session);
                        forwadName = "mainPwChange";
                        // 확인 비밀번호가 새 비밀번호와 다릅니다.
                        request.setAttribute("MESSAGE", getMessage(request, "MESSAGE.MSG0001"));
                        break;
                    }
                    // 비밀번호 복잡도 체크
                    else if ("Y".equals(MwareConfig.getIsPwSafetyLength()) && Pattern.matches(regPt,loginDTO.getNewPassWord()) == false) {
                        loginService.unBound(session);
                        forwadName = "mainPwChange";
                        // 비밀번호는 숫자,영문,특수문자를 포함한 8~12자만 사용 가능합니다.
                        request.setAttribute("MESSAGE", getMessage(request, "MESSAGE.MSG220"));
                        break;
                        
                    } 
                    // 비밀번호 공백 체크
                    else if (!(loginDTO.getNewPassWord().trim().length() > 0)) {
                        loginService.unBound(session);
                        forwadName = "mainPwChange";
                        // 비밀번호를 공백으로 지정하실 수 없습니다.
                        request.setAttribute("MESSAGE", getMessage(request, "MESSAGE.MSG221"));
                        break;
                    }
                    else {
                        maChangePwService.updateDetail(maChangePwDTO);
                    }
                    
                    // 사용중이 아니라면 login 처리한다.
                    setSession(session,  configService.findLanguage(), userInfoList);
                    forwadName = "findUser";
                    break;
                }
                // 로그인 시도 유저ID가 이미 로그인되어 있다면
                else
                {
                    /*
                     * 이미 다른 세션에서  로그인 되어 있는 상태에서 다시 로그인 시도 할때
                     * 사용자에게 로그인 할 것인지 확인 하게 한다.
                     */
                	request.setAttribute("MESSAGE", "LOGINERROR");
                	break;
                }               
            case LOGOUT:
                loginService.unBound(session);
                setLocale(request, new Locale(configService.findLanguage()));
                break;
            case UNLOAD:
                loginService.unBound(session);
                forwadName = "logout";
                break;
            case CALL_PAGE :
                userInfoList = getUserInfo(request, loginForm, false);
                if (userInfoList.size() > 0)
                {
                    //========================================================
                    // 이미 로그인된 유저인지 체크한다. 
                    // 로그인된 유저라면 강제 로그아웃 시키고, session을 로그인 시킨다.
                    if (loginService.isUsing(userNo))
                    {
                        loginService.isForceLogOut(userNo, session.getId());
                    }
                    //========================================================
                    
                    if(!chkCcUserNum(request, userInfoList))
                	{
                        loginService.unBound(session);
                        forwadName = "index";
                        // 사용자 수가 초과되었습니다.
                        request.setAttribute("MESSAGE", getMessage(request, "MESSAGE.MSG1000"));
                        break;
                	}
                    
                    // 현재 login user 로그인 처리한다.
                    setSession(session, configService.findLanguage(), userInfoList);

                    return callPage(request);
                }
                
                //========================================================================================
                // 인사DB에 등록 사용자가 아닙니다. \\n 관리자에게 문의 바랍니다.
                request.setAttribute("MESSAGE", getMessage(request, "MESSAGE.MSG0008"));
                //========================================================================================
                
                break;
            case CANCEL:
            	forwadName = "index";
            	break;
            default:
                /*
                 * 현재 session ID로 login Users 해쉬테이블에 값이 존재하는지를 체크한다. 
                 * 해쉬테이블에 존재한다면 Main 화면을 보여주고
                 * 존재하지 않는 다면 index(로그인)화면을 보여준다.
                 * 로그인을 한 후 같은 브라우저로 다른 웹사이트로 이동을 하였다가 주소창에 주소를 입력하고  들어가면 
                 * 로그인 없이 바로 이동할 수 있도록 한다.
                 */
                existsLoginUser = existsLoginUser(request);
                if (existsLoginUser)
                {
                    forwadName = "findUser";
                    break;
                }
            
                // 다시 로긴해야하는경우 그전의 session 을 invalidate 한다.
                loginService.unBound(session);
                
                
                setLocale(request, new Locale(configService.findLanguage()));
                
                break;
        }
       
        // index.jsp 화면으로 보여질때 
        if ("index".equals(forwadName))
        {
            //=================================
            // index page Select box(language)
//            setPageSelect(request, loginForm);
            //=================================
        }
        
        // LOG IN 성공
        if ("findUser".equals(forwadName) && !existsLoginUser)
        {
            loginSuccess(request, loginForm);
        }

        return  mapping.findForward(forwadName);
    }
    
    /**
     * 로그인 성공
     * @author  javaworker
     * @version $Id: LoginAction.java,v 1.2 2013/10/08 00:51:30 pochul2423 Exp $
     * @since   1.0
     * 
     * @param request
     */
    private void loginSuccess(HttpServletRequest request, LoginForm loginForm)
    {
        LoginService loginService = (LoginService) getBean("loginService");
        LoginDTO loginDTO = loginForm.getLoginDTO();
        
        HttpSession session = request.getSession();
        User loginUser = (User) session.getAttribute(request.getSession().getId());
        
        // 로그인 이력을 남긴다.
        loginService.insertLogHist(loginUser, request);
        // 로그인 시도 이력을 남긴다.
        loginService.insertLoginTryLog(loginDTO, request, "Y");
    }

    /**
     * User 정보를 조회하고 인증한다.
     * @author  javaworker
     * @version $Id: LoginAction.java,v 1.2 2013/10/08 00:51:30 pochul2423 Exp $
     * @since   1.0
     * 
     * @param request
     * @param loginForm
     * @param valid
     * @return
     * @throws Exception 
     */
    private List getUserInfo(HttpServletRequest request, LoginForm loginForm, boolean valid) throws Exception
    { 
        LoginService loginService = (LoginService) getBean("loginService");
        LoginDTO loginDTO = loginForm.getLoginDTO();

        if("".equals(loginDTO.getUserNo()))
        {
        	User userDTO = loginForm.getUserDTO();
        	loginDTO.setUserNo(userDTO.getUserNo());
        	loginDTO.setLocale(userDTO.getLang());
        	loginDTO.setCompNo(userDTO.getCompNo());
        }
        
        List userInfoList = loginService.findUserInfo(loginDTO);     // user 정보 조회

        // User가 없는 경우
        if(userInfoList == null || userInfoList.size() <= 0)
        {
            // 로그인 시도 이력을 남긴다.
            loginService.insertLoginTryLog(loginDTO, request, "N");
            
            Map alertMap = new HashMap();
            alertMap.put("code", "WRONGIDPW");
            alertMap.put("pwFailCnt", 0);
            alertMap.put("pwFailLimitCnt", 0);
            String jsonString = new Gson().toJson(alertMap);
            request.setAttribute("ALERT", jsonString);
            
            // ID 혹은 Password가 잘못되었습니다.
            request.setAttribute("MESSAGE", getMessage(request, "MESSAGE.MSG0003"));
            
            return null;
        }
        
        Map hash = (Map)userInfoList.get(0);
        String isLocked = StringUtil.valueOf(hash.get("ISLOCKED"));
        String loginFailCnt = StringUtil.valueOf(hash.get("LOGINFAILCNT"));
        String usrGrpId = StringUtil.valueOf(hash.get("USRGRPID"));
        String managerRemoteAddress = request.getRemoteAddr();
        String prefix = "";
        String[] parts = managerRemoteAddress.split("\\.");
        if (parts.length >= 2) {
            prefix = parts[0] + "." + parts[1];  // 앞 2개 옥텟만 저장
        }
        
        List userAccessAddressList = loginService.findAccessAddress(loginDTO);     // user 정보 조회
        String accessAddress = "";
        boolean isAccessiable = false;
        
        //관리자 혹은 개발자가 접속할때 내부망 IP 확인 (172.25.*.* 대역)
        if("27".equals(usrGrpId) || "87".equals(usrGrpId))
        {
        	if(!CommonUtil.isNullCheck(userAccessAddressList)) {
        		for(int i = 0 ; i < userAccessAddressList.size() ; i++) {
        			Map accessAdressMap = (Map)userAccessAddressList.get(i);
        			accessAddress = StringUtil.valueOf(accessAdressMap.get("ACCESSADDRESS"));
        			// 172.25.*.* 대역만 허용
        			if(accessAddress.startsWith(prefix)) {
        				isAccessiable = true;
        				break;
        			}
        		}
            	if(!isAccessiable && !(accessAddress.startsWith(prefix))) 
            	{
        			Map alertMap = new HashMap();
        			alertMap.put("code", "INACCESSUSER");
        			String jsonString = new Gson().toJson(alertMap);
        			request.setAttribute("ALERT", jsonString);
        			
        			// ID 혹은 Password가 잘못되었습니다.
//        			request.setAttribute("MESSAGE", getMessage(request, "MESSAGE.Z180.318"));
        			
        			return null;        		
            	}
        	}
        	

        }
        
        // true 인경우 password 를 비교하여 로그인 인증한다.
        if (valid)
        {
        	//암호 복호화
            String password = loginForm.getLoginDTO().getPassWord();
            //===============================================================
            // Encrypt Password
            String passwordEncrypt = CommonUtil.aesEncodeString(password);
            //===============================================================
                     
            if("Y".equals(isLocked) && !"0".equals(MwareConfig.getPwFailLimitCnt()))
            {
                // 로그인 시도 이력을 남긴다.
                loginService.insertLoginTryLog(loginDTO, request, "N");
                
                Map alertMap = new HashMap();
                alertMap.put("code", "LOCKUSER");
                String jsonString = new Gson().toJson(alertMap);
                request.setAttribute("ALERT", jsonString);
                
                return null;
            }
            
            String userPassword = StringUtil.valueOf(hash.get("PASSWORD"));
            
            // Password가 틀린경우 TACONFIG 의 superadmin password 와 같다면 어느 유저도 로긴 가능하다.
            if(!passwordEncrypt.equals(userPassword))
            {
            	// 로그인 시도 이력을 남긴다.
                loginService.insertLoginTryLog(loginDTO, request, "N");
                int pwFailCnt = Integer.valueOf(loginFailCnt).intValue()+1;
                
                Map alertMap = new HashMap();
                alertMap.put("code", "WRONGIDPW");
                alertMap.put("pwFailCnt", pwFailCnt);
                alertMap.put("pwFailLimitCnt", MwareConfig.getPwFailLimitCnt());
                String jsonString = new Gson().toJson(alertMap);
                request.setAttribute("ALERT", jsonString);
                
                // ID 혹은 Password가 잘못되었습니다.
                //request.setAttribute("MESSAGE", getMessage(request, "MESSAGE.MSG0003"));
                return null;
            }
            
            int interval;
            
            String changePwdDate = (String)hash.get("CHANGEPWDDATE");
         
            //changePwDate 가 널인경우 Login 처리한다
            if(changePwdDate!=""&&changePwdDate!=null)
            {
            	interval =DateUtil.getDayInterval(changePwdDate,DateUtil.getDate());
            }
            else
            {
            	interval=0;
            }
            	
            
            //Change Pw 가 Y 이며 변경한 날짜가 PW 변경주기보다 오래 되었다면 PW 변경 페이지를 로딩 한다.  데이터 없을떄 에러날수 있음.. 7.10
            if(("Y").equals(MwareConfig.getIsChangePwNeeded()) && interval>Integer.parseInt(MwareConfig.getPwChangeCycleDay()))
            {
            	hash.put("CHANGENEED", "Y");            	
/*            	System.out.println((String)hash.get("CHANGENEED")+"체인지");
            	System.out.println("메인페이지 소환");*/
            	
            }
            else
            {
            	hash.put("CHANGENEED", "N");  
            }
            loginService.setLoginDate(loginDTO);
           
            return userInfoList;
        }
        else
        {       	
            String validation = loginDTO.getValid();
        	if(!validation.equals("valid")) return null;
            return userInfoList;
        }
    }
    
    /**
     * 해당 Page로 forward
     * @author  javaworker
     * @version $Id: LoginAction.java,v 1.2 2013/10/08 00:51:30 pochul2423 Exp $
     * @since   1.0
     * 
     * @param request
     * @return
     */
    private ActionForward callPage(HttpServletRequest request)
    {
        String pageId = request.getParameter("PAGE_ID");
        
        String param = "?isDecoratorName=popupPage";
        
        // 작업요청 상세
        if ("eqMstrDetail".equals(pageId))
        {
            int eqMstrDetailAction = 0;
            String equipNo = request.getParameter("EQUIP_NO");
            
            param = param + "&strutsAction=" + eqMstrDetailAction +
                            "&eqMstrCommonDTO.equipNo=" + equipNo;
        }
        // 작업요청 상세
        else if ("woReqMstrDetail".equals(pageId))
        {
            int worMesDetailAction = 0;
            
            param = param + "&strutsAction=" + worMesDetailAction;
        }
        // 작업결과 상세
        else if ("woResultMstrDetail".equals(pageId))
        {
            int worMesDetailAction = 0;
            String woNo    = request.getParameter("WONO");
            
            param = param + "&strutsAction=" + worMesDetailAction +
                            "&woResultMstrCommonDTO.woNo=" + woNo;
        }
        
        return new ActionForward("/" + pageId + ".do" + param, true);
    }

    /**
     * Login 하지 않고, 특정 Service 를 호출한다.
     * @author  javaworker
     * @version $Id: LoginAction.java,v 1.2 2013/10/08 00:51:30 pochul2423 Exp $
     * @since   1.0
     * 
     * @param userInfoList
     * @param request2
     */
    private void callService(LoginForm loginForm, HttpServletRequest request) throws Exception
    {
        /*
        String serviceType = request.getParameter("SERVICE_TYPE");
        
        if ("WONO_APP".equals(serviceType))
        {            
            CommonAppService commonAppService = (CommonAppService)getBean("commonAppService");
            
            /*
             * 호출할 서비스를 기술한다.
             * wfType   : 문서 종류 (WO:작업지시서, PR:구매요청서, PO:구매요구서 등)
             * stepNum  : 결재 순번
             * authoNo  : 결재 문서 번호
             * authoBy  : 결재자
             * wfStatus : 결재(C:승인, B:전결, D:반려, E:취소)
            String wfType   = request.getParameter("WF_TYPE");
            String stepNum  = request.getParameter("STEP_NUM");
            String authoNo  = request.getParameter("AUTHO_NO");
            String authoBy  = loginForm.getLoginDTO().getUserID();
            String wfStatus = request.getParameter("WF_STATUS");
            
            int result = commonAppService.callAppService(wfType, stepNum, authoNo, authoBy, wfStatus);
            
            // 정상 처리
            if (result == 1)
            {
                request.setAttribute("RESULT_MSG", "처리 완료 되었습니다.");                
            }
            else
            {
                request.setAttribute("RESULT_MSG", "결재 처리가 정상 완료 되지 않았습니다.");    
            }
        }
        else
        {
            request.setAttribute("RESULT_MSG", "호출된 서비스를 찾을수 없습니다.");            
        }
        */        
    }

    /**
     * 현재 session ID로 login Users 해쉬테이블에 키 값이 존재하는지를  체크한다. 
     * @author  mentor
     * @version $Id: LoginAction.java,v 1.2 2013/10/08 00:51:30 pochul2423 Exp $
     * @since   1.0
     * 
     * @param request
     * @return true  : 있는 경우
     *         false : 없는 경우
     * @throws Exception
     */
    private boolean existsLoginUser(HttpServletRequest request) throws Exception
    {
        boolean result = false;
        
        String sessionId = request.getSession().getId(); //현재 session id 값을 얻어온다. 

        Enumeration e = BaseAction.getLoginUsers().keys();
        String key = "";
        while(e.hasMoreElements())
        {
            key = (String)e.nextElement();
            
            // Session Id가 있는지 비교한다.
            if (sessionId.equals(key)) //해쉬 테리블에 키 값이 존재하는지를 비교한다. 
            {
                result = true;
            }
        }    
        
        if(!"dream".equals(getUser(request).getPageType()))
        {
            result = false;
        }
        
        return result;
    }    
    
    /**
     * Session 을 User 객체에 저장
     * @param session 세션 객체
     * @param userID 사용자 아이디
     */
    public void setSession(HttpSession session, String lang, List userList)
    {
        /*
         * Session정보를 담는 객체
         */
        User user = new User();
        
        Map hash = (Map)userList.get(0);

        String id           = String.valueOf(hash.get("USERID")); //사용자 ID (Login)
        String userNo       = String.valueOf(hash.get("USERNO")); //사용자 번호 
        String name         = (String)hash.get("USERNAME");

        String group        = String.valueOf(hash.get("USRGRPID"));
        String groupName    = String.valueOf(hash.get("USRGRPNAME"));
        String compNo       = (String)hash.get("COMPNO");
        String initMenuId   = String.valueOf(hash.get("INITMENUID"));
        String initFileName = String.valueOf(hash.get("FILENAME"));
        
//        String language     = "en";
//        String languageId   = "en";
        String language     = (String)hash.get("LANG");
        String languageId   = String.valueOf(hash.get("LANGID"));
        String langDesc   = String.valueOf(hash.get("LANGDESC"));
       
       
        String deptId       = String.valueOf(hash.get("DEPTID"));
        String deptNo       = String.valueOf(hash.get("DEPTNO"));
        String deptDesc     = (String)hash.get("DEPTDESC");
        
        String filterDeptId       = String.valueOf(hash.get("FILTERDEPTID"));
        String filterDeptDesc     = (String)hash.get("FILTERDEPTDESC");

        String empId       = String.valueOf(hash.get("EMPID"));
        String empNo       = String.valueOf(hash.get("EMPNO"));
        String empName     = (String)hash.get("EMPNAME");
        
        String wcodeId       = String.valueOf(hash.get("WCODEID"));
        String wname         = (String)hash.get("WNAME");
        
        String twcodeId       = String.valueOf(hash.get("TWCODEID"));
        String twname         = (String)hash.get("TWNAME");
        
        String securGrade       = String.valueOf(hash.get("SECURGRADE"));
        String scrnFontSize     = String.valueOf(hash.get("SCRNFONTSIZE"));
        
        String ctPath     = String.valueOf(hash.get("CTPATH")); //CSS Path
        String shiftType         = String.valueOf(hash.get("SHIFTTYPE")); //교대조
        String shiftTypeDesc     = String.valueOf(hash.get("SHIFTTYPEDESC")); //교대조명
        
//        String eqLocId   = String.valueOf(hash.get("EQLOCID"));
//        String eqLocDesc = String.valueOf(hash.get("EQLOCDESC"));
        String eqLocId   = "null".equals(String.valueOf(hash.get("EQLOCID")))?"":String.valueOf(hash.get("EQLOCID"));
        String eqLocDesc = "null".equals(String.valueOf(hash.get("EQLOCDESC")))?"":String.valueOf(hash.get("EQLOCDESC"));
        String plant     = String.valueOf(hash.get("PLANT"));
        String plantDesc = String.valueOf(hash.get("PLANTDESC"));
        
        String alarmViewYn = String.valueOf(hash.get("ALARMVIEWYN"));
        
        String wkctrId   = String.valueOf(hash.get("WKCTRID"));
        String wkctrDesc = String.valueOf(hash.get("WKCTRDESC"));
        String eqCtgTypeId   = String.valueOf(hash.get("EQCTGTYPEID"));
        String eqCtgTypeDesc = String.valueOf(hash.get("EQCTGTYPEDESC"));
        String menuDisplay = String.valueOf(hash.get("MENUDISPLAY"));
        String locId = String.valueOf(hash.get("LOCID"));
        String apprCnt = String.valueOf(hash.get("APPRCNT"));
        
//        
//        String grade = hash.get("GRADE")==null?"":(String)hash.get("GRADE");
        
        
//        String pageType = (String)hash.get("PAGETYPE");
//        String skinType = (String)hash.get("SKINTYPE");
        user.setUserId(id);
        user.setUserNo(userNo);
        user.setUserName(name);
        
        user.setWorkLocId(locId);
        user.setUsrgrpId(group);
        user.setUsrgrpName(groupName);
        user.setCompNo(compNo);
        user.setInitMenuId(initMenuId);
        user.setFileName(initFileName);
        user.setLangId(languageId);
        user.setDeptId(deptId);
        user.setDeptNo(deptNo);
        user.setDeptDesc(deptDesc);
        user.setFilterDeptId(filterDeptId);
        user.setFilterDeptDesc(filterDeptDesc);
        user.setEmpId(empId);
        user.setEmpNo(empNo);
        user.setEmpName(empName);
        user.setWcodeId(wcodeId);
        user.setWname(wname);
        user.setTwcodeId(twcodeId);
        user.setTwname(twname);
        user.setSecurGrade(securGrade);
        user.setScrnFontSize(scrnFontSize);
        user.setCtPath(ctPath);
        user.setShiftType(shiftType);
        user.setShiftTypeDesc(shiftTypeDesc);
        user.setEqLocId(eqLocId);
        user.setEqLocDesc(eqLocDesc);
        user.setPlant(plant);
        user.setPlantDesc(plantDesc);
        user.setAlarmViewYn(alarmViewYn);
        user.setWkctrId(wkctrId);
        user.setWkctrDesc(wkctrDesc);
        user.setEqCtgTypeId(eqCtgTypeId);
        user.setEqCtgTypeDesc(eqCtgTypeDesc);
        user.setLangDesc(langDesc);
        user.setMenuDisplay(menuDisplay);
        user.setPageType("dream");
        
        user.setLoginTimeMillis(System.currentTimeMillis());
        
        user.setApprCnt(apprCnt);

        if(language == null) language = lang;
        //================================================
        // 언어 설정
        Locale locale = new Locale(language);
        user.setLocale(locale);
        session.setAttribute(Globals.LOCALE_KEY, locale);
        //=================================================
        
        // 현재 로그인한 User 객체를 저장한다.
        BaseAction.getLoginUsers().put(session.getId(), user);

        session.setAttribute(session.getId(), user);
        session.setAttribute("ctPath", ctPath=="null"?MwareConfig.getInitCtPath():ctPath);
    }
    
    
    /**
     * Check Concurrent User
     * @param request
     * @return
     */
    private boolean chkCcUserNum(HttpServletRequest request, List userList)
    {
    	/*boolean result = false;
    	int lgnCnt = 0;
        Hashtable loginUsersTable = BaseAction.getLoginUsers();
        // Key 추출
        Enumeration loginUsersEm = loginUsersTable.keys();
        String sysAdminGrp = MwareConfig.getSystemAdminGroup();
        String[] sysAdmGrpArr = null;
        if(sysAdminGrp != "") 
        {
        	if(sysAdminGrp.indexOf(",") >= 0) sysAdmGrpArr = sysAdminGrp.split(",");
        	else
        	{
        		sysAdmGrpArr = new String[1];
        		sysAdmGrpArr[0] = sysAdminGrp;
        	}
        }
        
        User user = null;
        int i = 1;
        while (loginUsersEm.hasMoreElements())
        {
            // User session Id 
            String loginUserKey = (String)loginUsersEm.nextElement();
            
            user = (User)loginUsersTable.get(loginUserKey);
             //시스템 유저가 아닌 유저들의 숫자를 파악. 
            boolean isSysUser = false;
            for(String admGrpStr : sysAdmGrpArr)
            {
            	if(admGrpStr.equals(user.getUsrgrpName())) isSysUser= true;
            }
            if(!isSysUser) lgnCnt++;
        }
        
        //System.out.println("시스템 유저를 제외한 현재 로그인 유저 갯수:"+lgnCnt);
        if(lgnCnt < 15) result = true;
        
        //현재 유저가 SYSTEM 권한 유저면 그냥 통과
        Map hash = (Map)userList.get(0);
        String groupName    = String.valueOf(hash.get("USRGRPNAME"));
        for(String admGrpStr : sysAdmGrpArr)
        {
        	if(admGrpStr.equals(groupName)) result= true;
        }
        
        return result;*/
    	return true;
    }
}