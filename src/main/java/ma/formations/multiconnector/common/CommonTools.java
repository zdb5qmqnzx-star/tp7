package ma.formations.multiconnector.common;

import org.springframework.stereotype.Component;
import java.text.SimpleDateFormat;
import java.util.Date;

@Component
public class CommonTools {
    private String dateFormat = "dd/MM/yyyy";

    public String getDateFormat() {
        return dateFormat;
    }

    public void setDateFormat(String dateFormat) {
        this.dateFormat = dateFormat;
    }

    public String dateToString(Date date) {
        if (date == null)
            return null;
        return new SimpleDateFormat(dateFormat).format(date);
    }

    public Date stringToDate(String date) {
        if (date == null || date.isEmpty())
            return null;
        try {
            return new SimpleDateFormat(dateFormat).parse(date);
        } catch (Exception e) {
            return null;
        }
    }
}
