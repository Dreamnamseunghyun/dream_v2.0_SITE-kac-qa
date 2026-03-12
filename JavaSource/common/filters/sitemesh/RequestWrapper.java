package common.filters.sitemesh;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;

public final class RequestWrapper extends HttpServletRequestWrapper {

    public RequestWrapper(HttpServletRequest servletRequest) {
        super(servletRequest);
    }

    public String[] getParameterValues(String parameter) {

      String[] values = super.getParameterValues(parameter);
      
      if (values==null)  {
                  return null;
          }
      //그리드 xml은 XSS 적용하지 않는다.
      if(parameter.equals("grid_xml"))
      {
    	  return values;
      }
      
      int count = values.length;

      String[] encodedValues = new String[count];

      for (int i = 0; i < count; i++) {
                 encodedValues[i] = cleanXSS(values[i]);
       }
      return encodedValues;
    }

    public String getParameter(String parameter) {

          String value = super.getParameter(parameter);
          if (value == null) {
                 return null;
                  }
          
          //그리드 xml은 XSS 적용하지 않는다.
          if(parameter.equals("grid_xml"))
          {
        	  return value;
          }

          return cleanXSS(value);
    }

    public String getHeader(String name) {

        String value = super.getHeader(name);

        if (value == null)

            return null;
        return cleanXSS(value);
    }

    private String cleanXSS(String value) {
        if (value == null) return null;
        
        // 악성 문자열 목록 (정규 표현식)
        String[] maliciousPatterns = {
            "<script.*?>", "</script>", 
            "<javascript.*?>", "</javascript>", 
            "<iframe.*?>", "</iframe>", 
            "<vbscript.*?>", "</vbscript>",
            "<img.*?>", "<marquee.*?>",
            "onerror", "onclick", "onload", "onmouseover", "onstart",
            "eval\\((.*)\\)", "expression", "javascript:", "vbscript:"
        };

        for (String pattern : maliciousPatterns) {
            value = value.replaceAll("(?i)" + pattern, ""); // (?i)는 대소문자 구분 없이
        }

        // 특정 XSS 이벤트 핸들러 제거
        value = value.replaceAll("(?i)onload", "no_onload")
                     .replaceAll("(?i)onclick", "no_onclick")
                     .replaceAll("(?i)onmouseover", "no_onmouseover")
                     .replaceAll("(?i)onmouseout", "no_onmouseout");

        // 필요시 다른 HTML 및 특수문자 이스케이프 추가 가능
        // 예: <script>, <, > 등을 HTML 이스케이프 처리하는 부분을 선택적으로 주석 해제
        //value = value.replaceAll("<", "&lt;").replaceAll(">", "&gt;");
        //value = value.replaceAll("\\(", "&#40;").replaceAll("\\)", "&#41;");
        //value = value.replaceAll("'", "&#39;");

        // SQL 키워드 필터링
        // update 는 파라미터로 오늘 이름중에 사용하는게 있어서 제외
        //String[] sqlKeywords = {"union", "select", "insert", "drop", "update", "where", "join", "substr", "substring"};
        String[] sqlKeywords = {"insert", "where", "substr", "substring"};
        for (String keyword : sqlKeywords) {
            value = value.replaceAll("(?i)" + keyword, "");
        }

        return value;
    }

}
