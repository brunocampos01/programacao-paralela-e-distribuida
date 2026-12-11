package com.brunocampos01;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.mock;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.junit.Test;

public class WordCountTest {

    @Test
    public void mapEmitsOnePerToken() throws Exception {
        List<String> emitted = new ArrayList<>();
        WordCount.Map.Context context = mock(WordCount.Map.Context.class);
        doAnswer(inv -> {
            // o Mapper reutiliza o mesmo Text, então copiamos o valor no momento da escrita
            emitted.add(inv.getArgument(0) + "=" + ((IntWritable) inv.getArgument(1)).get());
            return null;
        }).when(context).write(any(Text.class), any(IntWritable.class));

        new WordCount.Map().map(new LongWritable(0), new Text("this goal  this\tgoal"), context);

        assertEquals(Arrays.asList("this=1", "goal=1", "this=1", "goal=1"), emitted);
    }

    @Test
    public void reduceSumsCounts() throws Exception {
        List<String> emitted = new ArrayList<>();
        WordCount.Reduce.Context context = mock(WordCount.Reduce.Context.class);
        doAnswer(inv -> {
            emitted.add(inv.getArgument(0) + "=" + ((IntWritable) inv.getArgument(1)).get());
            return null;
        }).when(context).write(any(Text.class), any(IntWritable.class));

        new WordCount.Reduce().reduce(new Text("this"),
                Arrays.asList(new IntWritable(1), new IntWritable(2), new IntWritable(3)), context);

        assertEquals(Arrays.asList("this=6"), emitted);
    }
}
