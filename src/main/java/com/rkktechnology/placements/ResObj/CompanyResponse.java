
package com.rkktechnology.placements.ResObj;
import java.util.List;

import lombok.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CompanyResponse {
  private Long id;
private String companyName;
private String description;
private String email;
private String phone;
private String website;
private String industry;
private Integer size;
private Integer founded;
private String headOffice;
private String address;
private String hrName;
private String hrEmail;
private String hrPhone;
private byte[] logo;
 private String photoType;
private String brochure;
private List<String> benefits;
private List<String> locations;
}
