package enhance.dymos.malayout.mamold.service;

import java.io.IOException;

import enhance.dymos.malayout.mamold.dto.MaMoldLayoutCommonDTO;

/**
 * 금형layout service
 * @author  kim21017
 * @version $Id: MaMoldLayoutService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaMoldLayoutService
{     
	public String[][] findEquip(MaMoldLayoutCommonDTO maMoldLayoutCommonDTO) throws IOException;
}
