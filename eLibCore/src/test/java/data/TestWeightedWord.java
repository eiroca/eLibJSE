/**
 * Copyright (C) 1999-2026 Enrico Croce - AGPL >= 3.0
 *
 * This program is free software: you can redistribute it and/or modify it under the terms of the
 * GNU Affero General Public License as published by the Free Software Foundation, either version 3
 * of the License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without
 * even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU
 * Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License along with this program.
 * If not, see <http://www.gnu.org/licenses/>.
 **/
package data;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.Test;
import net.eiroca.library.data.WeightedWord;

public class TestWeightedWord {

  @Test
  public void testEqualsAndHashCode() {
    final WeightedWord a = new WeightedWord("word", 1.5);
    final WeightedWord b = new WeightedWord("word", 1.5);
    assertEquals(a, b);
    assertEquals(a.hashCode(), b.hashCode());
    assertNotEquals(a, new WeightedWord("word", 2.5));
    assertNotEquals(a, new WeightedWord("other", 1.5));
    assertNotEquals(a, null);
    assertNotEquals(a, "word");
  }

  @Test
  public void testNullWord() {
    final WeightedWord a = new WeightedWord(null, 1.0);
    final WeightedWord b = new WeightedWord(null, 1.0);
    assertEquals(a, b);
    assertEquals(a.hashCode(), b.hashCode());
    assertNotEquals(a, new WeightedWord("word", 1.0));
  }

  @Test
  public void testNaNWeight() {
    final WeightedWord a = new WeightedWord("word", Double.NaN);
    final WeightedWord b = new WeightedWord("word", Double.NaN);
    assertEquals(a, b);
    assertEquals(a.hashCode(), b.hashCode());
  }

  @Test
  public void testCollections() {
    final Set<WeightedWord> set = new HashSet<>();
    set.add(new WeightedWord("word", 1.5));
    set.add(new WeightedWord("word", 1.5));
    assertEquals(1, set.size());
    final Map<WeightedWord, String> map = new HashMap<>();
    map.put(new WeightedWord("word", 1.5), "value");
    assertEquals("value", map.get(new WeightedWord("word", 1.5)));
  }

}
