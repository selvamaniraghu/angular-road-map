Advanced Angular Topics

	=> Standalone components

		- Standalone components are Angular components that do not require an NgModule and can work independently.

		- They simplify application structure, improve lazy loading, and make Angular applications more modular and maintainable.

		- Standalone component = component without module.	

		=> Example:

			@Component({
			  selector: 'app-user',
			  standalone: true,
			  template: `<h1>User</h1>`,
			  imports: []
			})
			export class UserComponent {}

		=> How to Use

			bootstrapApplication(AppComponent);

			- No need for AppModule

		=> Importing Dependencies

			@Component({
			  standalone: true,
			  imports: [CommonModule]
			})

	=> Signals

		- Signals are a reactive state management feature in Angular that automatically tracks changes and updates the UI when data changes.

		- They provide a simpler and more efficient alternative to traditional change detection and are useful for managing local component state.

		- Signals = reactive state with automatic UI updates.

		=> Simple Idea

			👉 When data changes
			👉 Angular automatically updates UI
			👉 No need for manual change detection

		=> Example:

			import { signal } from '@angular/core';

			count = signal(0);

			// update value
			this.count.set(1);

			// read value
			this.count();

		=> Computed Signal

			total = computed(() => this.count() * 2);

			- Automatically updates when count changes

		=> Effect (Side Effects)

			effect(() => {
			  console.log(this.count());
			});

		=> Key Features

			- Reactive state management
			- Automatic UI updates
			- No need for RxJS in simple cases
			- Better performance
			- Fine-grained reactivity

	=> NgRx / state management

		- NgRx is a state management library for Angular that uses Redux pattern + RxJS to manage application state in a predictable way.

		- It uses a centralized store to manage application state, with actions to describe events, reducers to update state, effects for side effects like API calls, and selectors to retrieve data.

		Simple Idea:

			👉 Instead of storing data in components
			👉 Store it in a centralized store
			👉 Components read from store and dispatch actions

		Core Concepts

			1. Store

				- Central place to hold application state

			2. Actions

				- Events that describe what happened

					Example: export const loadUsers = createAction('[User] Load Users');

			3. Reducers

				- Functions that update state based on actions

					Example: 

						const reducer = createReducer(
						  initialState,
						  on(loadUsers, state => ({ ...state }))
						);

			4. Effects

				- Handle side effects like API calls

					Example:

						loadUsers$ = createEffect(() =>
						  this.actions$.pipe(
						    ofType(loadUsers),
						    switchMap(() => this.api.getUsers())
						  )
						);

			5. Selectors

				- Used to get data from store

					Example:

						this.store.select(selectUsers);

		Flow

			👉 Component → dispatch Action
			👉 Reducer → updates Store
			👉 Store → sends updated data
			👉 Component → UI updates

		When to Use NgRx

			- Large applications
			- Complex state
			- Multiple components sharing data

		Why NgRx?

			- Predictable state, better debugging, centralized data.

		NgRx vs Service

			Service → simple state
			NgRx → complex state

		What is Redux pattern?

			- Unidirectional data flow with single source of truth.

	=> Module Federation

		- Module Federation is a Webpack feature used in Angular to build micro frontends by allowing different applications to share and load modules dynamically at runtime. 
		It enables independent deployment and better scalability.

		Simple Idea:

			👉 Instead of one big app
			👉 Split into multiple smaller apps (micro frontends)
			👉 Load parts only when needed

		Key Concepts:

			1. Host Application

				- Main app that loads other apps

			2. Remote Application

				- External app that exposes modules

			3. Shared Modules

				- Common libraries shared between apps (e.g., Angular, RxJS)

		Example (Concept):

			// webpack config
			remotes: {
			  mfe1: "mfe1@http://localhost:4201/remoteEntry.js"
			}

			- Host loads module from remote app

		Flow

			👉 User opens app
			👉 Host loads remote module
			👉 Remote component renders

		Why Use Module Federation?

			- Micro frontend architecture
			- Independent deployment
			- Faster development
			- Scalable applications

		Difference between lazy loading and module federation?

			- Lazy loading → within same app
			- Module federation → across multiple apps

		Benefits?

			- Scalability, independent deployment, team separation

	=> Micro frontend

		- Micro frontend is an architectural approach where a large frontend application is divided into smaller, 
		independently developed and deployed applications that are combined to form a single user interface.

		Simple Idea:

			👉 Instead of one big frontend
			👉 Break into smaller apps (like modules)
			👉 Each team manages its own part

		How It Works:

			👉 Each micro app:

				- Runs independently
				- Can be deployed separately

			👉 Main app integrates them using:

				- Module Federation (Webpack)
				- APIs

		Key Features:

			- Independent development
			- Independent deployment
			- Technology flexibility
			- Scalable architecture

		Micro Frontend vs Monolithic Frontend:

			| Feature     | Micro Frontend | Monolithic     |
			| ----------- | -------------- | -------------- |
			| Structure   | Multiple apps  | Single app     |
			| Deployment  | Independent    | One deployment |
			| Scalability | High           | Limited        |

		Quick One-Liner:

			- Micro frontend = multiple small frontends working as one.

		How to implement in Angular?

			- Using Module Federation.

		Challenges?

			- Communication, shared state, performance.

		When to use?

			- Large applications with multiple teams.

	=> SSR (Angular Universal)

		- SSR in Angular is a technique where the application is rendered on the server using Angular Universal and sent as fully rendered HTML to the browser. 
		It improves performance, SEO, and initial load time.

		- SSR = render Angular app on server instead of browser.

		Simple Idea

			👉 Normally (CSR):

				- Browser downloads JS
				- Renders UI

			👉 With SSR:

				- Server renders HTML first
				- Browser displays instantly

		Angular Universal:

			- Angular Universal is a framework for server-side rendering (SSR) in the Angular ecosystem. 
			It allows Angular applications—normally executed in the browser—to be rendered on a server, generating static HTML pages before the client JavaScript loads. 
			This improves performance, search engine optimization (SEO), and perceived load times for users on slower networks.

			Key facts:

				* Initial release: 2016 (integrated into Angular CLI from v17, 2023) ([Stack Overflow][1])
				* Maintainer: Angular team at Google
				* Core feature: Server-side rendering (SSR) and prerendering
				* Primary runtime: Node.js (with Express by default)
				* Current integration: Merged into `@angular/ssr` in Angular CLI

			How it works:

				Angular Universal runs an Angular application in a server environment using the `@angular/platform-server` package. 
				When a user requests a page, the server executes the Angular app and produces pre-rendered HTML, which is sent to the browser. 
				Once the client bundles load, Angular hydrates the static markup into a fully interactive single-page application. 
				This approach combines fast initial rendering with dynamic client-side behavior.

			Benefits and use cases:

				Server-side rendering via Angular Universal enhances SEO by delivering crawlable HTML content and improves first-contentful-paint (FCP) metrics. 
				It is particularly effective for public-facing web applications that rely on discoverability and shareability—such as e-commerce, media, or marketing sites. 
				Enterprise teams also use it to optimize performance on low-powered or mobile devices and to support progressive web app (PWA) architectures.

			Framework integration and evolution:

				Originally a standalone package (`@nguniversal/express-engine`), Angular Universal has been absorbed into the Angular CLI starting from version 17. 
				Its functionality—server-side rendering and build-time prerendering—is now directly available via the `@angular/ssr` package, 
				simplifying setup and configuration for developers. Existing Universal projects remain supported under long-term support (LTS) versions 
				but are transitioning to the integrated CLI tooling.

			Typical setup:

				Developers enable Universal support using Angular CLI commands such as `ng add @angular/ssr`, which generates files like `server.ts`, `app.server.module.ts`, 
				and build targets in `angular.json`. The default Express-based server can be customized or replaced with other frameworks as long as they invoke Angular’s `renderModule()` API.

		Flow:

			👉 User requests page
			👉 Server renders HTML
			👉 Sends ready HTML
			👉 Angular loads JS (hydration)

		Benefits:

			🚀 Faster initial load
			🔍 Better SEO
			⚡ Improved performance
			📱 Better for slow devices

		Limitations:

			- More complex setup
			- Server load increases
			- Not all browser APIs work

		CSR vs SSR

			- CSR → browser renders
			- SSR → server renders

		What is hydration?

			- Attaching Angular functionality to server-rendered HTML.

		When to use SSR?

			SEO-heavy apps (e.g., e-commerce, blogs)

