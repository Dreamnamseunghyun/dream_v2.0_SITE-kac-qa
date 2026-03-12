package dream.part.stk.dto;

import common.bean.BaseDTO;

/**
 * 현재고 - 재활용 DTO
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 *
 */
public class PartStkRecListDTO extends BaseDTO
{
   /**회사 */
	private String compNo			="";
	/**재활용ID */
	private String recptstockId		="";
	/**partId*/
	private String partId			="";
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	public String getRecptstockId() {
		return recptstockId;
	}
	public void setRecptstockId(String recptstockId) {
		this.recptstockId = recptstockId;
	}
	public String getPartId() {
		return partId;
	}
	public void setPartId(String partId) {
		this.partId = partId;
	}
}
