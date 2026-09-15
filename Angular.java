Angular 

	1. Angular Core Concepts (Must Prepare)

		Components

			- What is a component in Angular?

			- Difference between Component vs Directive

			- Lifecycle hooks:

				- ngOnInit
				- ngOnChanges
				- ngDoCheck
				- ngAfterViewInit
				- ngOnDestroy

	2. Angular Architecture

		Important topics:

			- Modules (NgModule)
			- Components
			- Services
			- Dependency Injection
			- Routing
			- Pipes
			- Directives

	3. Data Binding (Very Important)

		Angular supports 4 types of binding

		| Type             | Example                  |
		| ---------------- | ------------------------ |
		| Interpolation    | `{{name}}`               |
		| Property binding | `[src]="imageUrl"`       |
		| Event binding    | `(click)="save()"`       |
		| Two-way binding  | `[(ngModel)]="username"` |

	4. Directives

		# Structural Directives

			- Change DOM structure.

				Examples:

					*ngIf
					*ngFor
					*ngSwitch

		# Attribute Directives

			- Change element behavior.

				Examples:

					- ngClass
					- ngStyle

		# Custom Directives

	5. Angular Services & Dependency Injection

		Why services?

			- Share data between components
			- Business logic
			- API calls

				Example:

					@Injectable({
					  providedIn: 'root'
					})
					export class UserService {
					  constructor(private http: HttpClient) {}
					}

	6. RxJS & Observables (VERY IMPORTANT)

		- What is Observable?
		- Difference between Observable vs Promise
		- What is Subject?
		- What is BehaviorSubject?
		- Operators:

			- map
			- switchMap
			- mergeMap
			- debounceTime

				Example:

					this.http.get('/api/users')
					.subscribe(res => {
					  console.log(res);
					});

	7. Angular Routing

			- RouterModule
			- Lazy loading
			- Route guards

	8. Angular Forms

		- Template Driven Forms
		- Reactive Forms

	9. Angular Performance (Senior Level)

		- Very important for 3+ years experience interviews

			- Change Detection
			- OnPush strategy
			- TrackBy in ngFor
			- Lazy loading
			- AOT compilation
			- Tree shaking

	10. Angular HTTP Client

		- HTTP Interceptors
		- Error handling
		- Retry
		- Token injection

	11. Advanced Angular Topics

		- Prepare these if applying for product companies.

			- Standalone components
			- Signals (Angular 16+)
			- NgRx / state management
			- Module Federation
			- Micro frontend
			- SSR (Angular Universal)

	12. Angular Problems

		1. Create a Custom Pipe
		2. Create a Custom Directive

	13. Angular Interview Questions (Very Common)

		- What is Angular?
		- Difference between AngularJS and Angular
		- What is TypeScript?
		- What is a decorator?
		- What is Change Detection?
		- What is Zone.js?

	14. Angular System Design Question (Very Common Now)

		How would you design a scalable Angular application?

			- Feature modules
			- Shared module
			- Core module

	15. Fullstack developer questions

		- Angular + Spring Boot integration
		- JWT authentication
		- API error handling
		- Performance optimization