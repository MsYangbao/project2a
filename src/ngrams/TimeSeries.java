package ngrams;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * An object for mapping a year number (e.g. 1996) to numerical data. Provides
 * utility methods useful for data analysis.
 *
 * @author Josh Hug
 */
public class TimeSeries extends TreeMap<Integer, Double> {

    /** If it helps speed up your code, you can assume year arguments to your NGramMap
     * are between 1400 and 2100. We've stored these values as the constants
     * MIN_YEAR and MAX_YEAR here. */
    public static final int MIN_YEAR = 1400;
    public static final int MAX_YEAR = 2100;

    /**
     * Constructs a new empty TimeSeries.
     */
    public TimeSeries() {
        super();
    }

    /**
     * Creates a copy of TS, but only between STARTYEAR and ENDYEAR,
     * inclusive of both end points.
     */
    public TimeSeries(TimeSeries ts, int startYear, int endYear) {
        super();
        // TODO: Fill in this constructor.
        for (Map.Entry<Integer, Double> entry : ts.entrySet()) {
            int year = entry.getKey();
            if (year >= startYear && year <= endYear) {
                this.put(year, entry.getValue());
            }
        }
    }

    /**
     * Returns all years for this TimeSeries (in any order).
     */
    public List<Integer> years() {
        // TODO: Fill in this method.
        List<Integer> tsList = new ArrayList<Integer>();
        for (Map.Entry<Integer, Double> entry : this.entrySet()) {
            tsList.add(entry.getKey());
        }
        return tsList;
    }

    /**
     * Returns all data for this TimeSeries (in any order).
     * Must be in the same order as years().
     */
    public List<Double> data() {
        // TODO: Fill in this method.
        List<Integer> tsList = this.years();
        List<Double> dataList = new ArrayList<Double>();
        for (int i=0; i < tsList.size(); i++) {
            dataList.add(this.get(tsList.get(i)));
        }
        return dataList;
    }

    /**
     * Returns the year-wise sum of this TimeSeries with the given TS. In other words, for
     * each year, sum the data from this TimeSeries with the data from TS. Should return a
     * new TimeSeries (does not modify this TimeSeries).
     *
     * If both TimeSeries don't contain any years, return an empty TimeSeries.
     * If one TimeSeries contains a year that the other one doesn't, the returned TimeSeries
     * should store the value from the TimeSeries that contains that year.
     */
    public TimeSeries plus(TimeSeries ts) {
        // TODO: Fill in this method.
        TimeSeries plusRes = new TimeSeries();
        if (ts.isEmpty() && this.isEmpty()) return plusRes;
        if (ts.isEmpty()) return (TimeSeries) this;
        if (this.isEmpty()) return ts;
        for (Map.Entry<Integer, Double> entry: this.entrySet()) {
            Integer nowKey = entry.getKey();
            if (ts.containsKey(nowKey)) {
                Double plusVal = entry.getValue() + ts.get(nowKey);
                plusRes.put(nowKey, plusVal);
            } else {
                plusRes.put(nowKey, entry.getValue());
            }
        }
        for (Map.Entry<Integer, Double> entry: ts.entrySet()) {
            Integer nowKey = entry.getKey();
            if (this.containsKey(nowKey)) {
                continue;
            } else {
                plusRes.put(nowKey, entry.getValue());
            }
        }
        return plusRes;
    }

    /**
     * Returns the quotient of the value for each year this TimeSeries divided by the
     * value for the same year in TS. Should return a new TimeSeries (does not modify this
     * TimeSeries).
     *
     * If TS is missing a year that exists in this TimeSeries, throw an
     * IllegalArgumentException.
     * If TS has a year that is not in this TimeSeries, ignore it.
     */
    public TimeSeries dividedBy(TimeSeries ts) throws Exception {
        // TODO: Fill in this method.
        if (ts.isEmpty() && this.isEmpty()) return null;
        TimeSeries divideRes = new TimeSeries();
        for (Map.Entry<Integer, Double> entry: this.entrySet()) {
            Integer thisKey = entry.getKey();
            if (ts.containsKey(thisKey)) {
                Double thisVal = entry.getValue() / ts.get(thisKey);
                divideRes.put(thisKey, thisVal);
            } else {
                Exception IllegalArgumentException = new Exception();
                throw IllegalArgumentException;
            }
        }
        return divideRes;
    }

    // TODO: Add any private helper methods.
    // TODO: Remove all TODO comments before submitting.
}
