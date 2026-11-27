# openflexo-technology-adapters — templates of technology adapters

**Status:** Template

The two templates that new OpenFlexo technology adapters are copied from, and the catalogue of all the adapters.

| Template | What it shows |
|---|---|
| `xx-ta` | the scaffold of every technology adapter: a plain text file whose lines an FML VirtualModel reads (fetch requests), plays (role) and inserts (edition action) |
| `dsl-ta` | a technology adapter whose files are read by a SableCC grammar of its own (`dsl-ta-parser`) |

[TA-CATALOG.md](TA-CATALOG.md) classifies the 24 adapters of the 3.0 release, gives the reference adapter of each family, states
the standards every adapter converges to (patterns R1…T5, statuses) and keeps their conformity grid.

## FML surface of the XX template

| Model slot | FML name | Roles | Edition actions | Fetch requests |
|---|---|---|---|---|
| `XXModelSlot` | `XXModelSlot` | `XXLineRole` | `AddXXLine` | `SelectXXLine`, `SelectUniqueXXLine` |

```fml
use org.openflexo.technologyadapter.xx.XXModelSlot as XX;

import org.openflexo.technologyadapter.xx.model.XXText;
import org.openflexo.technologyadapter.xx.model.XXLine;
import java.lang.String;
import java.util.List;

@URI("http://openflexo.org/xx-test/FML/TestXXVM.fml")
public model TestXXVM {

	public XXText text with XXModelSlot();

	create(required Resource<XXText> resource) {
		connect text using resource;
	}

	public List<XXLine> allLines() {
		return select XXLine from (text);
	}

	public XXLine addLine(int index, String newValue) {
		XXLine added = XX::AddXXLine(lineNumber=index, value=newValue) in (text);
		return added;
	}
}
```

More examples: the scripts of `xx-ta-test-rc/src/main/resources/TestResourceCenter/AutomatedTests/` and
`TestResourceCenter/XXErrorKinds/`.

## Modules of a technology adapter (as in `xx-ta`)

| Module | Content |
|---|---|
| `xx-ta` | adapter, model slot, resources, domain model (PAMELA), dictionaries |
| `xx-ta-ui` | controller, icons, module view, inspectors |
| `xx-ta-test` | tests: `AutomatedTests` runs the `.fmlscript` files, `TestXXErrorKinds` the typed errors, `TestXXRoundTrip` the save |
| `xx-ta-test-rc` | test resource center `http://openflexo.org/xx-test` |

## Build and test

From `openflexo-dev` (local sources of the whole platform):

    ./gradlew --continue :openflexo-technology-adapters:xx-ta-test:cleanTest :openflexo-technology-adapters:xx-ta-test:test

Tests run with `ignoreFailures = true`: read the `Results:` line, not the exit status.

## Known defects and backlog

[KNOWN_DEFECTS.md](KNOWN_DEFECTS.md) (`TA-D-<n>`) and [BACKLOG.md](BACKLOG.md) (`TA-F-<n>`). Issues: https://github.com/openflexo-team/openflexo-technology-adapters/issues

## License

Dual-licensed under the EUPL (1.1 or later) and the GNU GPL (3 or later), as stated in the header of each source file;
[LICENSE](LICENSE) holds the text of the GPL.
