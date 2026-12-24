use adw::prelude::*;
use gtk::glib;

fn main() -> glib::ExitCode {
    let app = adw::Application::builder()
        .application_id("tech.essentialsoftware.OfficeSuite")
        .build();

    app.connect_activate(|app| {
        let window = adw::ApplicationWindow::builder()
            .application(app)
            .title("Essential Office Suite")
            .default_width(1100)
            .default_height(760)
            .build();

        let stack = adw::ViewStack::new();
        stack.set_vexpand(true);

        add_page(
            &stack,
            &build_home_page(),
            "home",
            "Inicio",
            "user-home-symbolic",
        );
        add_page(
            &stack,
            &build_documents_page(),
            "documents",
            "Documentos",
            "text-x-generic-symbolic",
        );
        add_page(
            &stack,
            &build_mcp_page(),
            "mcp",
            "Conector MCP",
            "network-server-symbolic",
        );

        let switcher = adw::ViewSwitcher::new();
        switcher.set_stack(Some(&stack));

        let header = adw::HeaderBar::new();
        header.set_title_widget(Some(&switcher));

        let content = gtk::Box::new(gtk::Orientation::Vertical, 0);
        content.append(&header);
        content.append(&stack);

        window.set_content(Some(&content));
        window.present();
    });

    app.run()
}

fn add_page(
    stack: &adw::ViewStack,
    child: &impl IsA<gtk::Widget>,
    name: &str,
    title: &str,
    icon_name: &str,
) {
    let page = stack.add_titled(child, Some(name), title);
    page.set_icon_name(Some(icon_name));
}

fn build_home_page() -> adw::PreferencesPage {
    let page = adw::PreferencesPage::new();
    let group = adw::PreferencesGroup::builder()
        .title("Tu espacio de trabajo")
        .description("Crea, edita y colabora sin salir de Essential Office Suite.")
        .build();

    group.add(
        &adw::ActionRow::builder()
            .title("Documentos")
            .subtitle("Edita tus archivos de texto, hojas de cálculo y presentaciones.")
            .build(),
    );
    group.add(
        &adw::ActionRow::builder()
            .title("Conector MCP")
            .subtitle("Conecta tu cuenta para usar herramientas MCP.")
            .build(),
    );

    page.add(&group);
    page
}

fn build_documents_page() -> adw::PreferencesPage {
    let page = adw::PreferencesPage::new();
    let group = adw::PreferencesGroup::builder()
        .title("Documentos")
        .description("Todos tus archivos de office en un solo lugar.")
        .build();

    for (title, subtitle) in [
        ("Propuesta comercial.docx", "Documento · Editado ayer"),
        (
            "Presupuesto 2026.xlsx",
            "Hoja de cálculo · Editado el lunes",
        ),
        (
            "Reunión trimestral.pptx",
            "Presentación · Editado el viernes",
        ),
    ] {
        group.add(
            &adw::ActionRow::builder()
                .title(title)
                .subtitle(subtitle)
                .build(),
        );
    }

    page.add(&group);
    page
}

fn build_mcp_page() -> adw::PreferencesPage {
    let page = adw::PreferencesPage::new();
    let group = adw::PreferencesGroup::builder()
        .title("Conector MCP")
        .description("Conecta tu cuenta para usar herramientas MCP desde Essential Office Suite.")
        .build();

    let row = adw::ActionRow::builder()
        .title("Cuenta")
        .subtitle("Vista previa de la interfaz")
        .build();
    let button = gtk::Button::with_label("Conectar cuenta");
    let row_for_click = row.clone();
    button.connect_clicked(move |_| {
        row_for_click.set_subtitle("La conexión real requiere el servicio backend");
    });
    row.add_suffix(&button);
    group.add(&row);

    group.add(
        &adw::ActionRow::builder()
            .title("Sesiones seguras")
            .subtitle("Controla el acceso desde tu cuenta.")
            .build(),
    );

    page.add(&group);
    page
}
