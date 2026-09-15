Angular Performance

	=> AOT Compilation in Angular

		- AOT (Ahead-Of-Time) compilation is the process of compiling Angular templates and code at build time instead of runtime.

		- This improves performance, reduces bundle size, and detects errors early before the application runs.

		=> Simple Idea

			Angular converts:

				- HTML templates

				- TypeScript code

			- Into optimized JavaScript before the app runs in the browser

		=> AOT vs JIT

			| Feature          | AOT          | JIT         |
			| ---------------- | ------------ | ----------- |
			| Compilation Time | Build time   | Runtime     |
			| Performance      | Faster       | Slower      |
			| Bundle Size      | Smaller      | Larger      |
			| Errors           | Caught early | Caught late |

		=> Why AOT is Important

			🚀 Faster app startup
			📦 Smaller bundle size
			🛑 Early error detection
			🔒 More secure (no runtime compiler)

			Example:

				ng build --prod

				- Angular uses AOT compilation

				AOT = Compile before browser runs the app.

		=> Common Follow-Up Questions

			1. What is JIT?

				- Just-In-Time compilation happens at runtime in the browser.

			2. Why is AOT preferred in production?

				- Better performance and early error detection.

	=> Tree Shaking in Angular

		- Tree shaking is a process that removes unused code from the final bundle, making the application smaller and faster.

		- Tree shaking = removing unused code.

		=> Why It’s Important

			📦 Reduces bundle size
			🚀 Improves performance
			⚡ Faster load time

			Example:

				import { map, filter } from 'rxjs';

				👉 If only map is used
				➡️ filter will be removed during build

		=> How Angular Does It

			- Uses ES6 modules (import/export)
			- Works with build tools like Webpack / Angular CLI
			- Enabled in production build

		=> Common Follow-Up Questions

			1. When does tree shaking happen?

				- During production build.

			2. Why ES6 modules are required?

				- Because they allow static analysis to detect unused code.

			3. Does it work in development mode?

				- No, mainly in production builds.