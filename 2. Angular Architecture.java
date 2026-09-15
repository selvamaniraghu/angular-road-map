Angular Architecture

	- Angular follows a component-based architecture where the application is built using components, modules, and services. 
	Components control the UI, services handle business logic and API calls, and modules organize the application. 
	Angular uses dependency injection to manage dependencies and routing for navigation, making it scalable and maintainable.

	=> High-Level Flow

		User → Component → Service → API → Service → Component → View

	=> Core Building Blocks

		1. Components (UI Layer)

			- A component is the basic building block of Angular that controls a part of the UI using a template, logic, and styles.

			- Controls a part of UI (view)

			- Contains:

				- HTML (template)

				- TypeScript (logic)

				- CSS (style)

		2. Modules (App Organization)

			- A module is a container that groups related components, services, and directives to organize the application.

			- Organize application into blocks

			- Root module: AppModule

			- Feature modules for scalability

			Types:

				- Root Module

				- Feature Module

				- Shared Module

				- Core Module

		3. Templates (View Layer)

			- A template is an HTML view that displays data and binds it with the component logic.

			- HTML with Angular syntax

			Uses:

				- Interpolation → {{data}}

				- Directives → *ngIf, *ngFor

				- Pipes → | uppercase

		4. Services (Business Logic)

			- A service is used to handle business logic, API calls, and share data across components.

			Handle:

				- API calls

				- Data sharing

				- Business logic

		5. Dependency Injection (DI)

			- Dependency Injection is a design pattern where Angular provides required dependencies automatically instead of creating them manually.

			- Angular automatically provides dependencies

			Benefits:

				- Loose coupling

				- Reusability

				- Testability

		6. Directives

			- A directive is used to modify the behavior or structure of DOM elements.

			- Extend HTML behavior

			Types:

				- Structural → *ngIf, *ngFor

				- Attribute → ngClass, ngStyle

		7. Routing (Navigation)

			- Routing allows navigation between different views in a single-page Angular application.

			- Enables SPA navigation

			Supports:

				- Lazy loading

				- Route guards

		8. Pipes (Data Transformation)

			- A pipe is used to transform data in templates, such as formatting dates or text.

			- Transform data in UI

	=> Step-by-step:
	
		- User interacts with UI
		- Component handles event
		- Component calls Service
		- Service makes API call
		- Data returns to Service
		- Service sends data to Component
		- Component updates UI

