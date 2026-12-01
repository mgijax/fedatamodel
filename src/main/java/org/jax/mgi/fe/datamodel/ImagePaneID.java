package org.jax.mgi.fe.datamodel;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * ImagePaneID
 */
@Entity
@Table (name="expression_imagepane_id")
public class ImagePaneID extends AccessionID {

	private int imagepane_key;

    // ================= Getters and Setters ===================== //


	@Override
	public String toString() {
		return "ImagePaneID [imagepane_key=" + imagepane_key + ", "
				+ (accID != null ? "accID=" + accID + ", " : "")
				+ "isPreferred=" + isPreferred + ", isPrivate=" + isPrivate
				+ ", "
				+ (logicalDB != null ? "logicalDB=" + logicalDB + ", " : "")
				+ "uniqueKey=" + uniqueKey + "]";
	}
}
