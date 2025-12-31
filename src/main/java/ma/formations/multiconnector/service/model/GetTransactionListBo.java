package ma.formations.multiconnector.service.model;

import java.util.Date;

public class GetTransactionListBo {
    private String rib;
    private Date dateFrom;
    private Date dateTo;

    public GetTransactionListBo() {
    }

    public String getRib() {
        return rib;
    }

    public void setRib(String rib) {
        this.rib = rib;
    }

    public Date getDateFrom() {
        return dateFrom;
    }

    public void setDateFrom(Date dateFrom) {
        this.dateFrom = dateFrom;
    }

    public Date getDateTo() {
        return dateTo;
    }

    public void setDateTo(Date dateTo) {
        this.dateTo = dateTo;
    }
}
