import java.util.ArrayList;
import java.util.List;

public class Filter {
    private int treshold;
    private Logger logger = Logger.getInstance();

    public Filter(int treshold) {
        this.treshold = treshold;
        logger.log("Создан фильтр с порогом " + treshold);
    }

    public List<Integer> filterOut(List<Integer> source) {
        logger.log("Запускаем фильтрацию");
        List<Integer> result = new ArrayList<>();
        int passed = 0;

        for (Integer element : source) {
            if (element < treshold) {
                logger.log("Элемент \"" + element + "\" не проходит");
            } else {
                logger.log("Элемент \"" + element + "\" проходит");
                result.add(element);
                passed++;
            }
        }

        logger.log("Прошло фильтр " + passed + " элемента из " + source.size());
        return result;
    }
}