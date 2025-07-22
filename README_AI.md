<div id="top">

<!-- HEADER STYLE: COMPACT -->
<img src="readmeai_rus/assets/logos/ice.svg" width="30%" align="left" style="margin-right: 15px">

# TMP3IYS0DEC
<em></em>

<!-- BADGES -->
<!-- local repository, no metadata badges. -->

<em>Built with the tools and technologies:</em>

<img src="https://img.shields.io/badge/JSON-000000.svg?style=flat-square&logo=JSON&logoColor=white" alt="JSON">
<img src="https://img.shields.io/badge/XML-005FAD.svg?style=flat-square&logo=XML&logoColor=white" alt="XML">

<br clear="left"/>

## 🌈 Table of Contents

<details>
<summary>Table of Contents</summary>

- [🌈 Table of Contents](#-table-of-contents)
- [🔴 Overview](#-overview)
- [🟠 Features](#-features)
- [🟡 Project Structure](#-project-structure)
    - [🟢 Project Index](#-project-index)
- [🔵 Getting Started](#-getting-started)
    - [🟣 Prerequisites](#-prerequisites)
    - [⚫ Installation](#-installation)
    - [⚪ Usage](#-usage)
    - [🟤 Testing](#-testing)
- [🌟 Roadmap](#-roadmap)
- [🤝 Contributing](#-contributing)
- [📜 License](#-license)
- [✨ Acknowledgments](#-acknowledgments)

</details>

---

## 🔴 Overview



---

## 🟠 Features

|      | Component       | Details                              |
| :--- | :-------------- | :----------------------------------- |
| ⚙️  | **Architecture**  | <ul><li>Модульная архитектура</li><li>Использование паттерна Page Object</li></ul> |
| 🔩 | **Code Quality**  | <ul><li>Стандарты кодирования Java</li><li>Использование статического анализа</li></ul> |
| 📄 | **Documentation** | <ul><li>Отсутствует полная документация</li><li>Наличие комментариев в коде</li></ul> |
| 🔌 | **Integrations**  | <ul><li>Интеграция с Allure для отчетности</li><li>Поддержка Cucumber для BDD</li></ul> |
| 🧩 | **Modularity**    | <ul><li>Разделение на модули (features, commands)</li><li>Использование зависимостей через Maven</li></ul> |
| 🧪 | **Testing**       | <ul><li>Тестирование с использованием Selenide</li><li>Поддержка различных фреймворков (TestNG, Cucumber)</li></ul> |
| ⚡️  | **Performance**   | <ul><li>Оптимизация тестов с использованием Selenide</li><li>Асинхронные операции</li></ul> |
| 🛡️ | **Security**      | <ul><li>Отсутствие явных уязвимостей</li><li>Использование безопасных библиотек</li></ul> |
| 📦 | **Dependencies**  | <ul><li>Основные зависимости: Selenide, Cucumber, Allure</li><li>Поддержка JSON и REST API</li></ul> |
| 🚀 | **Scalability**   | <ul><li>Легкость добавления новых тестов</li><li>Поддержка параллельного выполнения тестов</li></ul> |

---

## 🟡 Project Structure

```sh
└── tmp3iys0dec/
    ├── README.md
    ├── fragments
    │   ├── DynamicFragmentExample.feature
    │   └── Example.feature
    ├── images
    │   ├── allure.png
    │   ├── allure_report.png
    │   ├── allure_report_steps.png
    │   ├── cucumber_compile.png
    │   └── run-feature.png
    ├── pom.xml
    └── src
        ├── main
        └── test
```

### 🟢 Project Index

<details open>
	<summary><b><code>TMP3IYS0DEC/</code></b></summary>
	<!-- __root__ Submodule -->
	<details>
		<summary><b>__root__</b></summary>
		<blockquote>
			<div class='directory-path' style='padding: 8px 0; color: #666;'>
				<code><b>⦿ __root__</b></code>
			<table style='width: 100%; border-collapse: collapse;'>
			<thead>
				<tr style='background-color: #f8f9fa;'>
					<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
					<th style='text-align: left; padding: 8px;'>Summary</th>
				</tr>
			</thead>
				<tr style='border-bottom: 1px solid #eee;'>
					<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/pom.xml'>pom.xml</a></b></td>
					<td style='padding: 8px;'>- Maven, обеспечивая управление зависимостями и настройками сборки<br>- Упрощает интеграцию с инструментами тестирования, такими как Cucumber и Selenide, а также поддерживает генерацию отчетов с помощью Allure<br>- Способствует стандартизации процесса разработки и тестирования, обеспечивая совместимость с различными библиотеками и фреймворками, что улучшает качество и надежность программного обеспечения.</td>
				</tr>
			</table>
		</blockquote>
	</details>
	<!-- fragments Submodule -->
	<details>
		<summary><b>fragments</b></summary>
		<blockquote>
			<div class='directory-path' style='padding: 8px 0; color: #666;'>
				<code><b>⦿ fragments</b></code>
			<table style='width: 100%; border-collapse: collapse;'>
			<thead>
				<tr style='background-color: #f8f9fa;'>
					<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
					<th style='text-align: left; padding: 8px;'>Summary</th>
				</tr>
			</thead>
				<tr style='border-bottom: 1px solid #eee;'>
					<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/fragments/DynamicFragmentExample.feature'>DynamicFragmentExample.feature</a></b></td>
					<td style='padding: 8px;'></td>
				</tr>
				<tr style='border-bottom: 1px solid #eee;'>
					<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/fragments/Example.feature'>Example.feature</a></b></td>
					<td style='padding: 8px;'>- Google<br>- Основная цель заключается в проверке корректности открытия виджета погоды и выполнения поиска по запросу Погода в Москве<br>- Данный фрагмент интегрируется в общую архитектуру проекта, способствуя улучшению качества и надежности пользовательского интерфейса.</td>
				</tr>
			</table>
		</blockquote>
	</details>
	<!-- src Submodule -->
	<details>
		<summary><b>src</b></summary>
		<blockquote>
			<div class='directory-path' style='padding: 8px 0; color: #666;'>
				<code><b>⦿ src</b></code>
			<!-- main Submodule -->
			<details>
				<summary><b>main</b></summary>
				<blockquote>
					<div class='directory-path' style='padding: 8px 0; color: #666;'>
						<code><b>⦿ src.main</b></code>
					<!-- java Submodule -->
					<details>
						<summary><b>java</b></summary>
						<blockquote>
							<div class='directory-path' style='padding: 8px 0; color: #666;'>
								<code><b>⦿ src.main.java</b></code>
							<!-- ru Submodule -->
							<details>
								<summary><b>ru</b></summary>
								<blockquote>
									<div class='directory-path' style='padding: 8px 0; color: #666;'>
										<code><b>⦿ src.main.java.ru</b></code>
									<!-- lanit Submodule -->
									<details>
										<summary><b>lanit</b></summary>
										<blockquote>
											<div class='directory-path' style='padding: 8px 0; color: #666;'>
												<code><b>⦿ src.main.java.ru.lanit</b></code>
											<!-- at Submodule -->
											<details>
												<summary><b>at</b></summary>
												<blockquote>
													<div class='directory-path' style='padding: 8px 0; color: #666;'>
														<code><b>⦿ src.main.java.ru.lanit.at</b></code>
													<!-- utils Submodule -->
													<details>
														<summary><b>utils</b></summary>
														<blockquote>
															<div class='directory-path' style='padding: 8px 0; color: #666;'>
																<code><b>⦿ src.main.java.ru.lanit.at.utils</b></code>
															<table style='width: 100%; border-collapse: collapse;'>
															<thead>
																<tr style='background-color: #f8f9fa;'>
																	<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																	<th style='text-align: left; padding: 8px;'>Summary</th>
																</tr>
															</thead>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/CompareUtil.java'>CompareUtil.java</a></b></td>
																	<td style='padding: 8px;'></td>
																</tr>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/DataGenerator.java'>DataGenerator.java</a></b></td>
																	<td style='padding: 8px;'></td>
																</tr>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/VariableUtil.java'>VariableUtil.java</a></b></td>
																	<td style='padding: 8px;'></td>
																</tr>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/VideoSaveHelper.java'>VideoSaveHelper.java</a></b></td>
																	<td style='padding: 8px;'>- Allure и удалять их из системы Selenoid<br>- Ожидает завершения обработки видео, что способствует более эффективному анализу результатов тестирования и улучшает качество отчетности, интегрируясь в общую архитектуру проекта.</td>
																</tr>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/ErrorMessage.java'>ErrorMessage.java</a></b></td>
																	<td style='padding: 8px;'>- URL<br>- Эти сообщения обеспечивают единообразие и понятность при выводе ошибок, что способствует улучшению пользовательского опыта и упрощает отладку<br>- В контексте архитектуры кодовой базы данный класс служит важным инструментом для централизованного управления текстами ошибок, повышая читаемость и поддерживаемость проекта.</td>
																</tr>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/Stand.java'>Stand.java</a></b></td>
																	<td style='padding: 8px;'>- Google и Yandex<br>- Обеспечивает функциональность для получения URL по имени стенда, что упрощает интеграцию и использование этих адресов в других частях кодовой базы<br>- Это способствует улучшению читаемости и поддерживаемости кода, а также централизует управление адресами стендов в проекте.</td>
																</tr>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/Sleep.java'>Sleep.java</a></b></td>
																	<td style='padding: 8px;'></td>
																</tr>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/JsonUtil.java'>JsonUtil.java</a></b></td>
																	<td style='padding: 8px;'>- JSON-данными, включая их парсинг в кодировке UTF-8 и извлечение значений по заданному JSON Path<br>- Использует библиотеки Jackson и JsonPath для обработки данных, что позволяет эффективно управлять структурой JSON<br>- В случае некорректного формата JSON, добавляет информацию об ошибке в отчет Allure, что способствует улучшению качества и надежности приложения.</td>
																</tr>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/RegexUtil.java'>RegexUtil.java</a></b></td>
																	<td style='padding: 8px;'></td>
																</tr>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/ContextHolder.java'>ContextHolder.java</a></b></td>
																	<td style='padding: 8px;'>- Var_name}%<br>- Это решение способствует улучшению тестирования и повышает гибкость архитектуры, обеспечивая изоляцию данных и предотвращая конфликты между потоками.</td>
																</tr>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/FileUtil.java'>FileUtil.java</a></b></td>
																	<td style='padding: 8px;'>- JSON-файлы<br>- Утилита играет ключевую роль в архитектуре, поддерживая модульность и повторное использование кода в различных частях приложения.</td>
																</tr>
															</table>
															<!-- reflections Submodule -->
															<details>
																<summary><b>reflections</b></summary>
																<blockquote>
																	<div class='directory-path' style='padding: 8px 0; color: #666;'>
																		<code><b>⦿ src.main.java.ru.lanit.at.utils.reflections</b></code>
																	<table style='width: 100%; border-collapse: collapse;'>
																	<thead>
																		<tr style='background-color: #f8f9fa;'>
																			<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																			<th style='text-align: left; padding: 8px;'>Summary</th>
																		</tr>
																	</thead>
																		<tr style='border-bottom: 1px solid #eee;'>
																			<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/reflections/ReflectionUtil.java'>ReflectionUtil.java</a></b></td>
																			<td style='padding: 8px;'></td>
																		</tr>
																	</table>
																</blockquote>
															</details>
															<!-- selenide Submodule -->
															<details>
																<summary><b>selenide</b></summary>
																<blockquote>
																	<div class='directory-path' style='padding: 8px 0; color: #666;'>
																		<code><b>⦿ src.main.java.ru.lanit.at.utils.selenide</b></code>
																	<table style='width: 100%; border-collapse: collapse;'>
																	<thead>
																		<tr style='background-color: #f8f9fa;'>
																			<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																			<th style='text-align: left; padding: 8px;'>Summary</th>
																		</tr>
																	</thead>
																		<tr style='border-bottom: 1px solid #eee;'>
																			<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/selenide/DriverManager.java'>DriverManager.java</a></b></td>
																			<td style='padding: 8px;'>- Selenide<br>- Он адаптируется к различным браузерам и конфигурациям окружения, включая удаленные настройки<br>- Также реализуется интеграция с Allure для отчетности и управление параметрами загрузки файлов<br>- Это ключевой компонент архитектуры, обеспечивающий стабильность и гибкость тестового процесса.</td>
																		</tr>
																	</table>
																	<!-- command Submodule -->
																	<details>
																		<summary><b>command</b></summary>
																		<blockquote>
																			<div class='directory-path' style='padding: 8px 0; color: #666;'>
																				<code><b>⦿ src.main.java.ru.lanit.at.utils.selenide.command</b></code>
																			<table style='width: 100%; border-collapse: collapse;'>
																			<thead>
																				<tr style='background-color: #f8f9fa;'>
																					<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																					<th style='text-align: left; padding: 8px;'>Summary</th>
																				</tr>
																			</thead>
																				<tr style='border-bottom: 1px solid #eee;'>
																					<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/selenide/command/Commands.java'>Commands.java</a></b></td>
																					<td style='padding: 8px;'>- Selenide обеспечивают расширенные возможности для работы с элементами пользовательского интерфейса, позволяя выполнять мягкие проверки условий<br>- Это улучшает управление ассерциями в тестах, минимизируя количество сбоев и повышая стабильность тестирования<br>- Интеграция с конфигурациями и менеджером ассертов позволяет гибко настраивать таймауты и обрабатывать исключения, что способствует более надежной архитектуре тестовой кодовой базы.</td>
																				</tr>
																			</table>
																		</blockquote>
																	</details>
																	<!-- extensions Submodule -->
																	<details>
																		<summary><b>extensions</b></summary>
																		<blockquote>
																			<div class='directory-path' style='padding: 8px 0; color: #666;'>
																				<code><b>⦿ src.main.java.ru.lanit.at.utils.selenide.extensions</b></code>
																			<table style='width: 100%; border-collapse: collapse;'>
																			<thead>
																				<tr style='background-color: #f8f9fa;'>
																					<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																					<th style='text-align: left; padding: 8px;'>Summary</th>
																				</tr>
																			</thead>
																				<tr style='border-bottom: 1px solid #eee;'>
																					<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/selenide/extensions/CustomSelenidePageFactory.java'>CustomSelenidePageFactory.java</a></b></td>
																					<td style='padding: 8px;'>- Page объектов позволяет улучшить гибкость и расширяемость системы тестирования<br>- Использование кастомной фабрики обеспечивает возможность внедрения дополнительных функциональных возможностей и адаптаций, что способствует более эффективному управлению страницами в рамках архитектуры проекта<br>- Это решение интегрируется в общую структуру, усиливая взаимодействие компонентов и повышая качество тестирования.</td>
																				</tr>
																				<tr style='border-bottom: 1px solid #eee;'>
																					<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/selenide/extensions/CustomCommands.java'>CustomCommands.java</a></b></td>
																					<td style='padding: 8px;'>- Selenide достигается за счет переопределения и добавления новых методов для работы с элементами<br>- Класс обеспечивает гибкость в управлении веб-элементами, позволяя адаптировать поведение тестов под специфические требования проекта<br>- Это улучшает читаемость и поддерживаемость тестового кода, интегрируясь в общую архитектуру системы для повышения эффективности автоматизации тестирования.</td>
																				</tr>
																			</table>
																		</blockquote>
																	</details>
																</blockquote>
															</details>
															<!-- web Submodule -->
															<details>
																<summary><b>web</b></summary>
																<blockquote>
																	<div class='directory-path' style='padding: 8px 0; color: #666;'>
																		<code><b>⦿ src.main.java.ru.lanit.at.utils.web</b></code>
																	<!-- annotations Submodule -->
																	<details>
																		<summary><b>annotations</b></summary>
																		<blockquote>
																			<div class='directory-path' style='padding: 8px 0; color: #666;'>
																				<code><b>⦿ src.main.java.ru.lanit.at.utils.web.annotations</b></code>
																			<table style='width: 100%; border-collapse: collapse;'>
																			<thead>
																				<tr style='background-color: #f8f9fa;'>
																					<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																					<th style='text-align: left; padding: 8px;'>Summary</th>
																				</tr>
																			</thead>
																				<tr style='border-bottom: 1px solid #eee;'>
																					<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/web/annotations/Name.java'>Name.java</a></b></td>
																					<td style='padding: 8px;'>- Name предназначена для идентификации элементов страницы в сценариях Cucumber, что упрощает процесс тестирования и обеспечивает более высокую читаемость тестов<br>- Она применяется к полям и классам, позволяя разработчикам легко связывать элементы пользовательского интерфейса с соответствующими тестовыми сценариями<br>- Это способствует улучшению структуры и организации кода в рамках всей архитектуры проекта.</td>
																				</tr>
																			</table>
																		</blockquote>
																	</details>
																	<!-- properties Submodule -->
																	<details>
																		<summary><b>properties</b></summary>
																		<blockquote>
																			<div class='directory-path' style='padding: 8px 0; color: #666;'>
																				<code><b>⦿ src.main.java.ru.lanit.at.utils.web.properties</b></code>
																			<table style='width: 100%; border-collapse: collapse;'>
																			<thead>
																				<tr style='background-color: #f8f9fa;'>
																					<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																					<th style='text-align: left; padding: 8px;'>Summary</th>
																				</tr>
																			</thead>
																				<tr style='border-bottom: 1px solid #eee;'>
																					<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/web/properties/WebConfigurations.java'>WebConfigurations.java</a></b></td>
																					<td style='padding: 8px;'></td>
																				</tr>
																				<tr style='border-bottom: 1px solid #eee;'>
																					<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/web/properties/Configurations.java'>Configurations.java</a></b></td>
																					<td style='padding: 8px;'></td>
																				</tr>
																			</table>
																		</blockquote>
																	</details>
																	<!-- pagecontext Submodule -->
																	<details>
																		<summary><b>pagecontext</b></summary>
																		<blockquote>
																			<div class='directory-path' style='padding: 8px 0; color: #666;'>
																				<code><b>⦿ src.main.java.ru.lanit.at.utils.web.pagecontext</b></code>
																			<table style='width: 100%; border-collapse: collapse;'>
																			<thead>
																				<tr style='background-color: #f8f9fa;'>
																					<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																					<th style='text-align: left; padding: 8px;'>Summary</th>
																				</tr>
																			</thead>
																				<tr style='border-bottom: 1px solid #eee;'>
																					<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/web/pagecontext/WebPage.java'>WebPage.java</a></b></td>
																					<td style='padding: 8px;'></td>
																				</tr>
																				<tr style='border-bottom: 1px solid #eee;'>
																					<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/web/pagecontext/PageCache.java'>PageCache.java</a></b></td>
																					<td style='padding: 8px;'>- PageCache позволяет добавлять, получать и проверять страницы по имени, что способствует упрощению взаимодействия с различными компонентами приложения<br>- Это улучшает организацию кода и повышает его читаемость, обеспечивая надежную основу для автоматизации тестирования в архитектуре проекта.</td>
																				</tr>
																				<tr style='border-bottom: 1px solid #eee;'>
																					<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/web/pagecontext/Environment.java'>Environment.java</a></b></td>
																					<td style='padding: 8px;'>- Environment, который управляет доступом к веб-страницам, заданным пользователем<br>- Он инициализирует кеш страниц, извлекая классы с аннотациями, и обеспечивает их доступность для сценариев<br>- Это позволяет централизовать управление страницами и упрощает взаимодействие с ними в рамках всей кодовой базы.</td>
																				</tr>
																				<tr style='border-bottom: 1px solid #eee;'>
																					<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/web/pagecontext/PageManager.java'>PageManager.java</a></b></td>
																					<td style='padding: 8px;'>- PageManager, который обеспечивает хранение и доступ к объекту текущей страницы<br>- Он позволяет устанавливать и получать текущую страницу, что критично для корректного выполнения тестов<br>- Это упрощает управление состоянием страниц в рамках тестирования, обеспечивая стабильность и предсказуемость в процессе взаимодействия с веб-приложением.</td>
																				</tr>
																			</table>
																		</blockquote>
																	</details>
																</blockquote>
															</details>
															<!-- allure Submodule -->
															<details>
																<summary><b>allure</b></summary>
																<blockquote>
																	<div class='directory-path' style='padding: 8px 0; color: #666;'>
																		<code><b>⦿ src.main.java.ru.lanit.at.utils.allure</b></code>
																	<table style='width: 100%; border-collapse: collapse;'>
																	<thead>
																		<tr style='background-color: #f8f9fa;'>
																			<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																			<th style='text-align: left; padding: 8px;'>Summary</th>
																		</tr>
																	</thead>
																		<tr style='border-bottom: 1px solid #eee;'>
																			<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/allure/AllureLogger.java'>AllureLogger.java</a></b></td>
																			<td style='padding: 8px;'>- Allure обеспечивает интеграцию с системой отчетности Allure, улучшая видимость и анализ тестов<br>- Он добавляет скриншоты при выполнении шагов, устанавливает статусы для шагов в зависимости от их результатов и скрывает шаги-фрагменты под спойлерами для упрощения восприятия отчетов<br>- Это способствует более эффективному управлению тестами и повышает качество отчетности в рамках архитектуры проекта.</td>
																		</tr>
																		<tr style='border-bottom: 1px solid #eee;'>
																			<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/utils/allure/AllureHelper.java'>AllureHelper.java</a></b></td>
																			<td style='padding: 8px;'>- Allure для управления отчетами о тестировании достигается через реализацию вспомогательных методов, позволяющих добавлять шаги, прикреплять скриншоты и видео, а также обновлять статусы шагов<br>- Это способствует улучшению видимости и отслеживаемости тестовых процессов в рамках архитектуры проекта, обеспечивая более качественное представление результатов тестирования и упрощая анализ.</td>
																		</tr>
																	</table>
																</blockquote>
															</details>
														</blockquote>
													</details>
													<!-- hooks Submodule -->
													<details>
														<summary><b>hooks</b></summary>
														<blockquote>
															<div class='directory-path' style='padding: 8px 0; color: #666;'>
																<code><b>⦿ src.main.java.ru.lanit.at.hooks</b></code>
															<table style='width: 100%; border-collapse: collapse;'>
															<thead>
																<tr style='background-color: #f8f9fa;'>
																	<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																	<th style='text-align: left; padding: 8px;'>Summary</th>
																</tr>
															</thead>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/hooks/WebHooks.java'>WebHooks.java</a></b></td>
																	<td style='padding: 8px;'></td>
																</tr>
															</table>
														</blockquote>
													</details>
													<!-- actions Submodule -->
													<details>
														<summary><b>actions</b></summary>
														<blockquote>
															<div class='directory-path' style='padding: 8px 0; color: #666;'>
																<code><b>⦿ src.main.java.ru.lanit.at.actions</b></code>
															<table style='width: 100%; border-collapse: collapse;'>
															<thead>
																<tr style='background-color: #f8f9fa;'>
																	<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																	<th style='text-align: left; padding: 8px;'>Summary</th>
																</tr>
															</thead>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/actions/WebActions.java'>WebActions.java</a></b></td>
																	<td style='padding: 8px;'></td>
																</tr>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/actions/WebChecks.java'>WebChecks.java</a></b></td>
																	<td style='padding: 8px;'>- URL, проверки видимости и состояния элементов на странице, а также для работы с текстом элементов<br>- Эти функции способствуют повышению стабильности и точности тестов, интегрируясь в общую архитектуру проекта, что позволяет разработчикам эффективно управлять взаимодействием с веб-интерфейсом.</td>
																</tr>
															</table>
														</blockquote>
													</details>
													<!-- assertion Submodule -->
													<details>
														<summary><b>assertion</b></summary>
														<blockquote>
															<div class='directory-path' style='padding: 8px 0; color: #666;'>
																<code><b>⦿ src.main.java.ru.lanit.at.assertion</b></code>
															<table style='width: 100%; border-collapse: collapse;'>
															<thead>
																<tr style='background-color: #f8f9fa;'>
																	<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																	<th style='text-align: left; padding: 8px;'>Summary</th>
																</tr>
															</thead>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/assertion/ExtendedAssert.java'>ExtendedAssert.java</a></b></td>
																	<td style='padding: 8px;'>- Allure позволяют улучшить видимость и анализ тестов<br>- Этот компонент играет ключевую роль в обеспечении надежности тестирования, позволяя выявлять и обрабатывать ошибки более эффективно в контексте всей кодовой базы.</td>
																</tr>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/assertion/AssertErrorType.java'>AssertErrorType.java</a></b></td>
																	<td style='padding: 8px;'></td>
																</tr>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/assertion/AssertsManager.java'>AssertsManager.java</a></b></td>
																	<td style='padding: 8px;'>- Singleton, он гарантирует, что экземпляр менеджера утверждений создается и используется в контексте каждого потока<br>- Это позволяет эффективно управлять состоянием утверждений, обеспечивая надежность тестирования и упрощая процесс обработки ошибок в рамках всей кодовой базы.</td>
																</tr>
															</table>
														</blockquote>
													</details>
													<!-- pages Submodule -->
													<details>
														<summary><b>pages</b></summary>
														<blockquote>
															<div class='directory-path' style='padding: 8px 0; color: #666;'>
																<code><b>⦿ src.main.java.ru.lanit.at.pages</b></code>
															<table style='width: 100%; border-collapse: collapse;'>
															<thead>
																<tr style='background-color: #f8f9fa;'>
																	<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																	<th style='text-align: left; padding: 8px;'>Summary</th>
																</tr>
															</thead>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/pages/GooglePage.java'>GooglePage.java</a></b></td>
																	<td style='padding: 8px;'>- Google в контексте автоматизации тестирования веб-приложений<br>- Основная цель заключается в создании абстракции для взаимодействия с элементами поиска, такими как поле ввода и кнопка<br>- Это позволяет упростить и стандартизировать процесс тестирования, обеспечивая удобный доступ к функциональности страницы и улучшая читаемость и поддержку кода в рамках всей кодовой базы.</td>
																</tr>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/pages/GoogleResultPage.java'>GoogleResultPage.java</a></b></td>
																	<td style='padding: 8px;'>- Google, обеспечивая взаимодействие с элементами интерфейса<br>- Основная цель заключается в упрощении автоматизации тестирования, позволяя легко находить и управлять виджетами, такими как виджет погоды<br>- Интеграция с архитектурой проекта способствует созданию устойчивых и масштабируемых тестов, улучшая общую эффективность процесса тестирования веб-приложений.</td>
																</tr>
															</table>
														</blockquote>
													</details>
													<!-- api Submodule -->
													<details>
														<summary><b>api</b></summary>
														<blockquote>
															<div class='directory-path' style='padding: 8px 0; color: #666;'>
																<code><b>⦿ src.main.java.ru.lanit.at.api</b></code>
															<table style='width: 100%; border-collapse: collapse;'>
															<thead>
																<tr style='background-color: #f8f9fa;'>
																	<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																	<th style='text-align: left; padding: 8px;'>Summary</th>
																</tr>
															</thead>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/api/ApiRequest.java'>ApiRequest.java</a></b></td>
																	<td style='padding: 8px;'>- API-запросов, управляя параметрами, заголовками и телом запроса<br>- Интеграция с Allure позволяет отслеживать запросы и ответы для улучшения тестирования<br>- Компонент активно использует конфигурации и утилиты проекта, обеспечивая гибкость и удобство в работе с RESTful API, что способствует более эффективному взаимодействию с внешними сервисами.</td>
																</tr>
															</table>
															<!-- listeners Submodule -->
															<details>
																<summary><b>listeners</b></summary>
																<blockquote>
																	<div class='directory-path' style='padding: 8px 0; color: #666;'>
																		<code><b>⦿ src.main.java.ru.lanit.at.api.listeners</b></code>
																	<table style='width: 100%; border-collapse: collapse;'>
																	<thead>
																		<tr style='background-color: #f8f9fa;'>
																			<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																			<th style='text-align: left; padding: 8px;'>Summary</th>
																		</tr>
																	</thead>
																		<tr style='border-bottom: 1px solid #eee;'>
																			<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/api/listeners/RestAssuredCustomLogger.java'>RestAssuredCustomLogger.java</a></b></td>
																			<td style='padding: 8px;'>- RestAssured обеспечивает детализированное логирование запросов и ответов в процессе тестирования API<br>- Он захватывает информацию о URL, методах, заголовках, параметрах запроса и теле, а также статус-кодах и содержимом ответов<br>- Это способствует улучшению отладки и мониторинга, позволяя разработчикам эффективно анализировать взаимодействие с API в рамках архитектуры проекта.</td>
																		</tr>
																	</table>
																</blockquote>
															</details>
															<!-- models Submodule -->
															<details>
																<summary><b>models</b></summary>
																<blockquote>
																	<div class='directory-path' style='padding: 8px 0; color: #666;'>
																		<code><b>⦿ src.main.java.ru.lanit.at.api.models</b></code>
																	<table style='width: 100%; border-collapse: collapse;'>
																	<thead>
																		<tr style='background-color: #f8f9fa;'>
																			<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																			<th style='text-align: left; padding: 8px;'>Summary</th>
																		</tr>
																	</thead>
																		<tr style='border-bottom: 1px solid #eee;'>
																			<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/api/models/RequestModel.java'>RequestModel.java</a></b></td>
																			<td style='padding: 8px;'>- HTTP-запросами в рамках архитектуры проекта<br>- Она инкапсулирует информацию о методе, теле, пути и URL запроса, обеспечивая удобный интерфейс для работы с этими данными<br>- Использование данной модели упрощает процесс сериализации и десериализации, что способствует более эффективному взаимодействию компонентов системы.</td>
																		</tr>
																	</table>
																</blockquote>
															</details>
															<!-- properties Submodule -->
															<details>
																<summary><b>properties</b></summary>
																<blockquote>
																	<div class='directory-path' style='padding: 8px 0; color: #666;'>
																		<code><b>⦿ src.main.java.ru.lanit.at.api.properties</b></code>
																	<table style='width: 100%; border-collapse: collapse;'>
																	<thead>
																		<tr style='background-color: #f8f9fa;'>
																			<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																			<th style='text-align: left; padding: 8px;'>Summary</th>
																		</tr>
																	</thead>
																		<tr style='border-bottom: 1px solid #eee;'>
																			<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/api/properties/RestConfigurations.java'>RestConfigurations.java</a></b></td>
																			<td style='padding: 8px;'>- REST API, обеспечивая гибкую загрузку параметров из различных источников, таких как файлы конфигурации, системные свойства и переменные окружения<br>- Это позволяет централизовать управление настройками, упрощая процесс конфигурирования и адаптации приложения к различным средам<br>- В контексте архитектуры кодовой базы способствует улучшению модульности и поддерживаемости проекта.</td>
																		</tr>
																	</table>
																</blockquote>
															</details>
														</blockquote>
													</details>
													<!-- aspects Submodule -->
													<details>
														<summary><b>aspects</b></summary>
														<blockquote>
															<div class='directory-path' style='padding: 8px 0; color: #666;'>
																<code><b>⦿ src.main.java.ru.lanit.at.aspects</b></code>
															<table style='width: 100%; border-collapse: collapse;'>
															<thead>
																<tr style='background-color: #f8f9fa;'>
																	<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																	<th style='text-align: left; padding: 8px;'>Summary</th>
																</tr>
															</thead>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/aspects/FragmentsAspect.java'>FragmentsAspect.java</a></b></td>
																	<td style='padding: 8px;'>- Cucumber для динамической модификации списка фич перед их выполнением<br>- Это позволяет повысить гибкость и адаптивность тестов, обеспечивая более точное соответствие требованиям и улучшая качество тестирования в рамках всей кодовой базы.</td>
																</tr>
															</table>
														</blockquote>
													</details>
													<!-- corecommonstep Submodule -->
													<details>
														<summary><b>corecommonstep</b></summary>
														<blockquote>
															<div class='directory-path' style='padding: 8px 0; color: #666;'>
																<code><b>⦿ src.main.java.ru.lanit.at.corecommonstep</b></code>
															<table style='width: 100%; border-collapse: collapse;'>
															<thead>
																<tr style='background-color: #f8f9fa;'>
																	<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																	<th style='text-align: left; padding: 8px;'>Summary</th>
																</tr>
															</thead>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/corecommonstep/CommonSteps.java'>CommonSteps.java</a></b></td>
																	<td style='padding: 8px;'>- Cucumber, позволяя интегрировать фрагменты сценариев в тестовые случаи<br>- Основная цель заключается в упрощении процесса тестирования, предоставляя возможность группировки шагов под спойлеры и улучшая отчетность в Alure<br>- Это способствует более структурированному и понятному подходу к тестированию, повышая читаемость и поддержку тестов в рамках всей кодовой базы.</td>
																</tr>
															</table>
															<!-- fragment Submodule -->
															<details>
																<summary><b>fragment</b></summary>
																<blockquote>
																	<div class='directory-path' style='padding: 8px 0; color: #666;'>
																		<code><b>⦿ src.main.java.ru.lanit.at.corecommonstep.fragment</b></code>
																	<table style='width: 100%; border-collapse: collapse;'>
																	<thead>
																		<tr style='background-color: #f8f9fa;'>
																			<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																			<th style='text-align: left; padding: 8px;'>Summary</th>
																		</tr>
																	</thead>
																		<tr style='border-bottom: 1px solid #eee;'>
																			<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/corecommonstep/fragment/FragmentReplacer.java'>FragmentReplacer.java</a></b></td>
																			<td style='padding: 8px;'>- FragmentReplacer## Описание<code>FragmentReplacer</code> — это ключевой компонент в архитектуре проекта, предназначенный для обработки и замены фрагментов в тестовых сценариях, написанных с использованием Gherkin<br>- Этот класс обеспечивает гибкость и модульность в управлении тестовыми сценариями, позволяя разработчикам легко адаптировать и изменять тестовые фрагменты без необходимости вносить изменения в основной код.## Основная цельОсновная цель <code>FragmentReplacer</code> заключается в упрощении процесса работы с тестовыми сценариями, обеспечивая возможность динамической замены и модификации фрагментов<br>- Это позволяет командам тестирования более эффективно управлять тестовыми данными и сценариями, что, в свою очередь, способствует повышению качества и надежности тестирования.## Использование в кодовой базеВ контексте всей кодовой базы, <code>FragmentReplacer</code> служит связующим звеном между различными компонентами тестирования, обеспечивая интеграцию с библиотеками Cucumber и Gherkin<br>- Он позволяет разработчикам легко внедрять изменения в тестовые сценарии, что делает процесс тестирования более адаптивным и менее подверженным ошибкам<br>- Это особенно важно в условиях быстрого изменения требований и необходимости частых обновлений тестов.Таким образом, <code>FragmentReplacer</code> играет важную роль в обеспечении устойчивости и гибкости тестовой архитектуры, что в конечном итоге способствует более высокому качеству программного обеспечения.</td>
																		</tr>
																		<tr style='border-bottom: 1px solid #eee;'>
																			<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/corecommonstep/fragment/GherkinResource.java'>GherkinResource.java</a></b></td>
																			<td style='padding: 8px;'>- Gherkin, который служит для обработки и предоставления данных в формате Gherkin в рамках архитектуры проекта<br>- Основная цель заключается в создании абстракции для работы с текстовыми ресурсами, позволяя интеграции с фреймворком Cucumber<br>- Это способствует более удобному управлению тестовыми сценариями и улучшает взаимодействие между компонентами системы, обеспечивая гибкость и расширяемость.</td>
																		</tr>
																		<tr style='border-bottom: 1px solid #eee;'>
																			<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/corecommonstep/fragment/GherkinSerializer.java'>GherkinSerializer.java</a></b></td>
																			<td style='padding: 8px;'>- Gherkin-формата обеспечивает преобразование сценариев Cucumber в структурированный вид, что упрощает их обработку и анализ<br>- Основная цель заключается в валидации синтаксиса и корректности сценариев, а также в создании удобного для чтения представления, что способствует улучшению взаимодействия между командами разработки и тестирования в рамках архитектуры проекта.</td>
																		</tr>
																		<tr style='border-bottom: 1px solid #eee;'>
																			<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/corecommonstep/fragment/CustomGherkinMessagesDataTableArgument.java'>CustomGherkinMessagesDataTableArgument.java</a></b></td>
																			<td style='padding: 8px;'>- Gherkin, обеспечивающая совместимость с фреймворком Cucumber<br>- Данный компонент позволяет эффективно управлять данными в формате таблицы, улучшая взаимодействие между шагами тестирования и обеспечивая гибкость в обработке данных<br>- Он играет ключевую роль в архитектуре проекта, способствуя более точному и удобному тестированию функциональности.</td>
																		</tr>
																		<tr style='border-bottom: 1px solid #eee;'>
																			<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/corecommonstep/fragment/CustomStep.java'>CustomStep.java</a></b></td>
																			<td style='padding: 8px;'>- CustomStep обеспечивает интеграцию пользовательских шагов в тестах, написанных с использованием Gherkin<br>- Он обрабатывает аргументы и определяет тип шага, что позволяет гибко управлять тестовыми сценариями<br>- Данный компонент играет ключевую роль в архитектуре проекта, обеспечивая совместимость с различными диалектами и упрощая процесс написания и выполнения тестов.</td>
																		</tr>
																		<tr style='border-bottom: 1px solid #eee;'>
																			<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/corecommonstep/fragment/CustomGherkinMessagesDocStringArgument.java'>CustomGherkinMessagesDocStringArgument.java</a></b></td>
																			<td style='padding: 8px;'>- CustomGherkinMessagesDocStringArgument обеспечивает обработку и представление аргументов DocString в рамках архитектуры проекта<br>- Он отвечает за хранение и предоставление информации о содержимом, типе и медиаформате аргумента, а также о строке, в которой он находится<br>- Это способствует улучшению взаимодействия с Cucumber и упрощает работу с тестовыми сценариями, обеспечивая гибкость и расширяемость системы.</td>
																		</tr>
																	</table>
																</blockquote>
															</details>
														</blockquote>
													</details>
													<!-- steps Submodule -->
													<details>
														<summary><b>steps</b></summary>
														<blockquote>
															<div class='directory-path' style='padding: 8px 0; color: #666;'>
																<code><b>⦿ src.main.java.ru.lanit.at.steps</b></code>
															<table style='width: 100%; border-collapse: collapse;'>
															<thead>
																<tr style='background-color: #f8f9fa;'>
																	<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																	<th style='text-align: left; padding: 8px;'>Summary</th>
																</tr>
															</thead>
																<tr style='border-bottom: 1px solid #eee;'>
																	<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/steps/VariableSteps.java'>VariableSteps.java</a></b></td>
																	<td style='padding: 8px;'>Allure обеспечивают прозрачность и отслеживаемость процесса генерации переменных.</td>
																</tr>
															</table>
															<!-- api Submodule -->
															<details>
																<summary><b>api</b></summary>
																<blockquote>
																	<div class='directory-path' style='padding: 8px 0; color: #666;'>
																		<code><b>⦿ src.main.java.ru.lanit.at.steps.api</b></code>
																	<table style='width: 100%; border-collapse: collapse;'>
																	<thead>
																		<tr style='background-color: #f8f9fa;'>
																			<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																			<th style='text-align: left; padding: 8px;'>Summary</th>
																		</tr>
																	</thead>
																		<tr style='border-bottom: 1px solid #eee;'>
																			<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/steps/api/ApiSteps.java'>ApiSteps.java</a></b></td>
																			<td style='padding: 8px;'>- API в рамках тестирования<br>- Позволяет создавать запросы, добавлять заголовки и параметры, отправлять запросы и проверять статус-коды ответов<br>- Также включает функциональность для извлечения данных из ответов и их сравнения, что способствует автоматизации тестирования и улучшению качества кода в проекте.</td>
																		</tr>
																	</table>
																	<!-- type_params Submodule -->
																	<details>
																		<summary><b>type_params</b></summary>
																		<blockquote>
																			<div class='directory-path' style='padding: 8px 0; color: #666;'>
																				<code><b>⦿ src.main.java.ru.lanit.at.steps.api.type_params</b></code>
																			<table style='width: 100%; border-collapse: collapse;'>
																			<thead>
																				<tr style='background-color: #f8f9fa;'>
																					<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																					<th style='text-align: left; padding: 8px;'>Summary</th>
																				</tr>
																			</thead>
																				<tr style='border-bottom: 1px solid #eee;'>
																					<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/steps/api/type_params/DataTableTypeContainer.java'>DataTableTypeContainer.java</a></b></td>
																					<td style='padding: 8px;'>- Cucumber для тестирования<br>- Использование этого компонента позволяет эффективно обрабатывать входные данные, представленные в виде таблиц, и преобразовывать их в структурированные объекты, что способствует улучшению читаемости и поддерживаемости тестов в рамках всей кодовой базы.</td>
																				</tr>
																			</table>
																		</blockquote>
																	</details>
																</blockquote>
															</details>
															<!-- web Submodule -->
															<details>
																<summary><b>web</b></summary>
																<blockquote>
																	<div class='directory-path' style='padding: 8px 0; color: #666;'>
																		<code><b>⦿ src.main.java.ru.lanit.at.steps.web</b></code>
																	<table style='width: 100%; border-collapse: collapse;'>
																	<thead>
																		<tr style='background-color: #f8f9fa;'>
																			<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																			<th style='text-align: left; padding: 8px;'>Summary</th>
																		</tr>
																	</thead>
																		<tr style='border-bottom: 1px solid #eee;'>
																			<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/steps/web/WindowWebSteps.java'>WindowWebSteps.java</a></b></td>
																			<td style='padding: 8px;'>- URL, работа с вкладками и закрытие страниц<br>- Интеграция с менеджером страниц позволяет эффективно управлять контекстом тестирования, что способствует улучшению структуры и читаемости тестов в кодовой базе проекта.</td>
																		</tr>
																		<tr style='border-bottom: 1px solid #eee;'>
																			<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/steps/web/WebCheckWebSteps.java'>WebCheckWebSteps.java</a></b></td>
																			<td style='padding: 8px;'>- Cucumber и Selenide<br>- Основная цель заключается в проверке наличия и отсутствия текста и элементов на страницах, а также в верификации текущего URL<br>- Эти шаги интегрируются в общую архитектуру проекта, позволяя легко управлять тестами и обеспечивать высокое качество пользовательского интерфейса.</td>
																		</tr>
																		<tr style='border-bottom: 1px solid #eee;'>
																			<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/steps/web/AbstractWebSteps.java'>AbstractWebSteps.java</a></b></td>
																			<td style='padding: 8px;'></td>
																		</tr>
																		<tr style='border-bottom: 1px solid #eee;'>
																			<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/steps/web/WebActionWebSteps.java'>WebActionWebSteps.java</a></b></td>
																			<td style='padding: 8px;'>- Selenide и Cucumber<br>- Основная цель заключается в упрощении взаимодействия с веб-элементами, такими как клики, ввод значений и управление состоянием чекбоксов<br>- Эти шаги интегрируются в общую архитектуру проекта, позволяя тестам быть более читаемыми и поддерживаемыми, что способствует повышению качества и надежности веб-приложений.</td>
																		</tr>
																		<tr style='border-bottom: 1px solid #eee;'>
																			<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/steps/web/DebugWebSteps.java'>DebugWebSteps.java</a></b></td>
																			<td style='padding: 8px;'>Cucumber позволяет интегрировать поведение приложения с его тестированием, повышая общую надежность и качество кода.</td>
																		</tr>
																	</table>
																	<!-- pages Submodule -->
																	<details>
																		<summary><b>pages</b></summary>
																		<blockquote>
																			<div class='directory-path' style='padding: 8px 0; color: #666;'>
																				<code><b>⦿ src.main.java.ru.lanit.at.steps.web.pages</b></code>
																			<table style='width: 100%; border-collapse: collapse;'>
																			<thead>
																				<tr style='background-color: #f8f9fa;'>
																					<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
																					<th style='text-align: left; padding: 8px;'>Summary</th>
																				</tr>
																			</thead>
																				<tr style='border-bottom: 1px solid #eee;'>
																					<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/java/ru/lanit/at/steps/web/pages/GooglePageWebSteps.java'>GooglePageWebSteps.java</a></b></td>
																					<td style='padding: 8px;'>- Google, обеспечивает интеграцию с архитектурой тестирования веб-приложений<br>- Используя менеджер страниц, данный компонент упрощает взаимодействие с элементами интерфейса Google, позволяя эффективно управлять состоянием и поведением тестов<br>- Это способствует улучшению структуры тестов и повышает их читаемость, что в свою очередь облегчает поддержку и расширение функциональности проекта.</td>
																				</tr>
																			</table>
																		</blockquote>
																	</details>
																</blockquote>
															</details>
														</blockquote>
													</details>
												</blockquote>
											</details>
										</blockquote>
									</details>
								</blockquote>
							</details>
						</blockquote>
					</details>
					<!-- resources Submodule -->
					<details>
						<summary><b>resources</b></summary>
						<blockquote>
							<div class='directory-path' style='padding: 8px 0; color: #666;'>
								<code><b>⦿ src.main.resources</b></code>
							<!-- META-INF Submodule -->
							<details>
								<summary><b>META-INF</b></summary>
								<blockquote>
									<div class='directory-path' style='padding: 8px 0; color: #666;'>
										<code><b>⦿ src.main.resources.META-INF</b></code>
									<table style='width: 100%; border-collapse: collapse;'>
									<thead>
										<tr style='background-color: #f8f9fa;'>
											<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
											<th style='text-align: left; padding: 8px;'>Summary</th>
										</tr>
									</thead>
										<tr style='border-bottom: 1px solid #eee;'>
											<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/resources/META-INF/aop.xml'>aop.xml</a></b></td>
											<td style='padding: 8px;'></td>
										</tr>
									</table>
									<!-- services Submodule -->
									<details>
										<summary><b>services</b></summary>
										<blockquote>
											<div class='directory-path' style='padding: 8px 0; color: #666;'>
												<code><b>⦿ src.main.resources.META-INF.services</b></code>
											<table style='width: 100%; border-collapse: collapse;'>
											<thead>
												<tr style='background-color: #f8f9fa;'>
													<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
													<th style='text-align: left; padding: 8px;'>Summary</th>
												</tr>
											</thead>
												<tr style='border-bottom: 1px solid #eee;'>
													<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/resources/META-INF/services/io.qameta.allure.listener.TestLifecycleListener'>io.qameta.allure.listener.TestLifecycleListener</a></b></td>
													<td style='padding: 8px;'>- AllureLogger, который реализует интерфейс TestLifecycleListener<br>- Это позволяет отслеживать жизненный цикл тестов и собирать метрики, что способствует улучшению качества тестирования и упрощает анализ результатов<br>- Данная архитектурная составляющая играет ключевую роль в повышении прозрачности и управляемости процесса тестирования в рамках всей кодовой базы.</td>
												</tr>
												<tr style='border-bottom: 1px solid #eee;'>
													<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/resources/META-INF/services/io.qameta.allure.listener.StepLifecycleListener'>io.qameta.allure.listener.StepLifecycleListener</a></b></td>
													<td style='padding: 8px;'>- Allure достигается через регистрацию слушателя жизненного цикла шагов<br>- Это позволяет отслеживать и логировать события в процессе тестирования, улучшая видимость и анализ результатов<br>- В контексте архитектуры проекта, данная интеграция способствует повышению качества тестирования и упрощает процесс отладки, обеспечивая более глубокое понимание выполнения тестов.</td>
												</tr>
											</table>
										</blockquote>
									</details>
									<!-- defaultservices Submodule -->
									<details>
										<summary><b>defaultservices</b></summary>
										<blockquote>
											<div class='directory-path' style='padding: 8px 0; color: #666;'>
												<code><b>⦿ src.main.resources.META-INF.defaultservices</b></code>
											<table style='width: 100%; border-collapse: collapse;'>
											<thead>
												<tr style='background-color: #f8f9fa;'>
													<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
													<th style='text-align: left; padding: 8px;'>Summary</th>
												</tr>
											</thead>
												<tr style='border-bottom: 1px solid #eee;'>
													<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/resources/META-INF/defaultservices/com.codeborne.selenide.impl.PageObjectFactory'>com.codeborne.selenide.impl.PageObjectFactory</a></b></td>
													<td style='padding: 8px;'>- Selenide, способствует более эффективному тестированию и автоматизации, улучшая читаемость и поддержку кода<br>- Внедрение данной фабрики страниц позволяет разработчикам сосредоточиться на бизнес-логике, минимизируя технические детали взаимодействия с веб-элементами.</td>
												</tr>
												<tr style='border-bottom: 1px solid #eee;'>
													<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/main/resources/META-INF/defaultservices/com.codeborne.selenide.commands.Commands'>com.codeborne.selenide.commands.Commands</a></b></td>
													<td style='padding: 8px;'>- Selenide достигается через реализацию пользовательских команд, что позволяет улучшить взаимодействие с веб-приложениями<br>- Эти команды интегрируются в архитектуру проекта, обеспечивая более гибкое и удобное управление тестами<br>- Такой подход способствует повышению читаемости и поддерживаемости тестового кода, а также упрощает процесс автоматизации тестирования, что в конечном итоге улучшает качество программного обеспечения.</td>
												</tr>
											</table>
										</blockquote>
									</details>
								</blockquote>
							</details>
						</blockquote>
					</details>
				</blockquote>
			</details>
			<!-- test Submodule -->
			<details>
				<summary><b>test</b></summary>
				<blockquote>
					<div class='directory-path' style='padding: 8px 0; color: #666;'>
						<code><b>⦿ src.test</b></code>
					<!-- java Submodule -->
					<details>
						<summary><b>java</b></summary>
						<blockquote>
							<div class='directory-path' style='padding: 8px 0; color: #666;'>
								<code><b>⦿ src.test.java</b></code>
							<table style='width: 100%; border-collapse: collapse;'>
							<thead>
								<tr style='background-color: #f8f9fa;'>
									<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
									<th style='text-align: left; padding: 8px;'>Summary</th>
								</tr>
							</thead>
								<tr style='border-bottom: 1px solid #eee;'>
									<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/test/java/Runner.java'>Runner.java</a></b></td>
									<td style='padding: 8px;'>- Cucumber с использованием TestNG, интегрируя возможности отчетности через Allure<br>- Основная цель заключается в организации и выполнении сценариев тестирования, что способствует улучшению качества программного обеспечения<br>- Параллельное выполнение сценариев позволяет оптимизировать время тестирования, а структура проекта поддерживает модульность и переиспользование кода, что упрощает дальнейшее развитие и поддержку тестовой базы.</td>
								</tr>
							</table>
						</blockquote>
					</details>
					<!-- resources Submodule -->
					<details>
						<summary><b>resources</b></summary>
						<blockquote>
							<div class='directory-path' style='padding: 8px 0; color: #666;'>
								<code><b>⦿ src.test.resources</b></code>
							<table style='width: 100%; border-collapse: collapse;'>
							<thead>
								<tr style='background-color: #f8f9fa;'>
									<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
									<th style='text-align: left; padding: 8px;'>Summary</th>
								</tr>
							</thead>
								<tr style='border-bottom: 1px solid #eee;'>
									<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/test/resources/suite.xml'>suite.xml</a></b></td>
									<td style='padding: 8px;'></td>
								</tr>
							</table>
							<!-- features Submodule -->
							<details>
								<summary><b>features</b></summary>
								<blockquote>
									<div class='directory-path' style='padding: 8px 0; color: #666;'>
										<code><b>⦿ src.test.resources.features</b></code>
									<!-- api Submodule -->
									<details>
										<summary><b>api</b></summary>
										<blockquote>
											<div class='directory-path' style='padding: 8px 0; color: #666;'>
												<code><b>⦿ src.test.resources.features.api</b></code>
											<table style='width: 100%; border-collapse: collapse;'>
											<thead>
												<tr style='background-color: #f8f9fa;'>
													<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
													<th style='text-align: left; padding: 8px;'>Summary</th>
												</tr>
											</thead>
												<tr style='border-bottom: 1px solid #eee;'>
													<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/test/resources/features/api/Books.feature'>Books.feature</a></b></td>
													<td style='padding: 8px;'>- GET запроса к API книжного магазина<br>- Сценарий включает создание контекстных переменных, отправку запроса и проверку статуса ответа<br>- Также осуществляется извлечение и сравнение данных о книге, что позволяет убедиться в корректности работы API<br>- Этот компонент тестирования интегрируется в общую архитектуру проекта, обеспечивая надежность и стабильность функционала.</td>
												</tr>
												<tr style='border-bottom: 1px solid #eee;'>
													<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/test/resources/features/api/Github.feature'>Github.feature</a></b></td>
													<td style='padding: 8px;'>- API GitHub для репозитория Selenide обеспечивает уверенность в корректности работы интеграции<br>- Сценарий включает выполнение GET-запроса, валидацию статуса ответа и извлечение ключевых данных, таких как имя, идентификатор и язык проекта<br>- Это способствует поддержанию качества кода и надежности системы в рамках общей архитектуры проекта.</td>
												</tr>
												<tr style='border-bottom: 1px solid #eee;'>
													<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/test/resources/features/api/PetStore.feature'>PetStore.feature</a></b></td>
													<td style='padding: 8px;'>- PetStore обеспечивает проверку функциональности создания и получения данных пользователей<br>- Сценарий включает генерацию случайных значений для полей пользователя, отправку POST-запроса для создания нового юзера и последующий GET-запрос для верификации корректности сохранённых данных<br>- Это позволяет гарантировать стабильность и надежность API, что критично для обеспечения качественного пользовательского опыта.</td>
												</tr>
											</table>
										</blockquote>
									</details>
									<!-- web Submodule -->
									<details>
										<summary><b>web</b></summary>
										<blockquote>
											<div class='directory-path' style='padding: 8px 0; color: #666;'>
												<code><b>⦿ src.test.resources.features.web</b></code>
											<table style='width: 100%; border-collapse: collapse;'>
											<thead>
												<tr style='background-color: #f8f9fa;'>
													<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
													<th style='text-align: left; padding: 8px;'>Summary</th>
												</tr>
											</thead>
												<tr style='border-bottom: 1px solid #eee;'>
													<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/test/resources/features/web/Example.feature'>Example.feature</a></b></td>
													<td style='padding: 8px;'>- Google, проверяя корректность работы страницы и взаимодействия с элементами интерфейса<br>- Сценарий включает открытие сайта, ввод поискового запроса и проверку наличия определенных элементов на странице результатов<br>- Это способствует поддержанию качества и стабильности приложения в рамках общей архитектуры кодовой базы, позволяя выявлять ошибки на ранних этапах разработки.</td>
												</tr>
												<tr style='border-bottom: 1px solid #eee;'>
													<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/test/resources/features/web/FragmentExample.feature'>FragmentExample.feature</a></b></td>
													<td style='padding: 8px;'>- Google через открытие различных фрагментов, включая страницу google.com и виджет погоды<br>- Сценарии проверяют корректность отображения информации и взаимодействие с динамическими фрагментами, что способствует улучшению пользовательского опыта и надежности приложения<br>- Данный компонент играет ключевую роль в архитектуре, обеспечивая интеграцию и тестирование различных элементов интерфейса.</td>
												</tr>
											</table>
										</blockquote>
									</details>
								</blockquote>
							</details>
							<!-- json Submodule -->
							<details>
								<summary><b>json</b></summary>
								<blockquote>
									<div class='directory-path' style='padding: 8px 0; color: #666;'>
										<code><b>⦿ src.test.resources.json</b></code>
									<table style='width: 100%; border-collapse: collapse;'>
									<thead>
										<tr style='background-color: #f8f9fa;'>
											<th style='width: 30%; text-align: left; padding: 8px;'>File Name</th>
											<th style='text-align: left; padding: 8px;'>Summary</th>
										</tr>
									</thead>
										<tr style='border-bottom: 1px solid #eee;'>
											<td style='padding: 8px;'><b><a href='/tmp/tmp3iys0dec/blob/master/src/test/resources/json/createUser.json'>createUser.json</a></b></td>
											<td style='padding: 8px;'>JSON-шаблон используется в тестах, что позволяет гарантировать корректность обработки данных пользователей в рамках архитектуры проекта, способствуя надежности и стабильности приложения.</td>
										</tr>
									</table>
								</blockquote>
							</details>
						</blockquote>
					</details>
				</blockquote>
			</details>
		</blockquote>
	</details>
</details>

---

## 🔵 Getting Started

### Необходимые условия (Prerequisites)

Для работы с этим проектом необходимы следующие зависимости:

- **Programming Language:** Java
- **Менеджер пакетов (Package Manager):** Maven

### Установка (Installation)

Соберите tmp3iys0dec из исходников и установите зависимости:

1. **Клонируйте репозиторий (Clone the repository):**

    ```sh
    ❯ git clone ../tmp3iys0dec
    ```

2. **Перейдите в директорию проекта (Navigate to the project directory):**

    ```sh
    ❯ cd tmp3iys0dec
    ```

3. **Установите зависимости (Install the dependencies):**

<!-- SHIELDS BADGE CURRENTLY DISABLED -->
	<!-- [![maven][maven-shield]][maven-link] -->
	<!-- REFERENCE LINKS -->
	<!-- [maven-shield]: https://img.shields.io/badge/Maven-C71A36.svg?style={badge_style}&logo=apache-maven&logoColor=white -->
	<!-- [maven-link]: https://maven.apache.org/ -->

	**Using [maven](https://maven.apache.org/):**

	```sh
	❯ mvn install
	```

### Использование (Usage)

Run the project with:

**Using [maven](https://maven.apache.org/):**
```sh
mvn exec:java
```

### Тестирование (Testing)

Tmp3iys0dec uses the {__test_framework__} test framework. Run the test suite with:

**Using [maven](https://maven.apache.org/):**
```sh
mvn test
```

---

## 🌟 Roadmap

- [X] **`Task 1`**: <strike>Реализована первая функциональность.</strike>
- [ ] **`Task 2`**: Реализация второй функциональности.
- [ ] **`Task 3`**: Реализация третьей функциональности.

---

## 🤝 Contributing

- **💬 [Присоединяйтесь к обсуждениям](https://LOCAL/tmp/tmp3iys0dec/discussions)**: Делитесь своими идеями, оставляйте отзывы или задавайте вопросы.
- **🐛 [Сообщайте об ошибках](https://LOCAL/tmp/tmp3iys0dec/issues)**: Отправляйте найденные баги или предложения по функционалу для проекта `tmp3iys0dec`.
- **💡 [Отправляйте Pull Requests](https://LOCAL/tmp/tmp3iys0dec/blob/main/CONTRIBUTING.md)**: Просматривайте открытые PR и создавайте свои.

<details closed>
<summary>Правила участия (Contributing Guidelines)</summary>

1. **Fork the Repository**: Сначала создайте fork репозитория проекта в вашем аккаунте на LOCAL.
2. **Clone Locally**: Клонируйте fork на свой локальный компьютер с помощью git.
   ```sh
   git clone /tmp/tmp3iys0dec
   ```
3. **Create a New Branch**: Всегда создавайте новую ветку с понятным именем.

   ```sh
   git checkout -b new-feature-x
   ```
4. **Make Your Changes**: Вносите и тестируйте изменения локально.
5. **Commit Your Changes**: Зафиксируйте изменения с понятным сообщением.

   ```sh
   git commit -m 'Implemented new feature x.'
   ```
6. **Push to LOCAL**: Запушьте изменения в ваш fork.

   ```sh
   git push origin new-feature-x
   ```
7. **Submit a Pull Request**: Создайте PR в оригинальный репозиторий. Подробно опишите изменения и мотивацию.
8. **Review**: После одобрения PR будет влит в основную ветку. Спасибо за вклад!

</details>

<details closed>
<summary>График контрибьюторов (Contributor Graph)</summary>
<br>
<p align="left">
   <a href="https://LOCAL{/tmp/tmp3iys0dec/}graphs/contributors">
      <img src="https://contrib.rocks/image?repo=tmp/tmp3iys0dec">
   </a>
</p>
</details>

---

## 📜 License

Tmp3iys0dec защищён лицензией [LICENSE](https://choosealicense.com/licenses). Подробнее смотрите в файле [LICENSE](https://choosealicense.com/licenses/).

---

## ✨ Acknowledgments

* Благодарности `contributors`, `inspiration`, `references` и т.д.

<div align="right">

[![][back-to-top]](#top)

</div>


[back-to-top]: https://img.shields.io/badge/-BACK_TO_TOP-151515?style=flat-square


---
