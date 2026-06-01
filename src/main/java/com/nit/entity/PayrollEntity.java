package com.nit.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PayrollEntity {
	String CompanyName;
	String currency;
	double taxRate;
	boolean OvertimEmbeded;

}
