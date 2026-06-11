package com.sominkor.salesminerals.dto.report;

import java.math.BigDecimal;

public record NumVal(BigDecimal val) implements ReportValue {}
