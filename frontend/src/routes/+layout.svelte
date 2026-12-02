<script lang="ts">
    import '#lib/ktor-svelte/app.css';
    import '#lib/custom.css';
    import Navbar from '#lib/components/Navbar.svelte';
    import Footer from '#lib/components/Footer.svelte';
    import {m} from '#i18n';
    import {project} from '#lib';
    import Background from "#lib/components/Background.svelte";

    let {children} = $props();
</script>

<svelte:head>
    <title>{project.author} - {m.portfolio()}</title>
</svelte:head>

<Navbar/>
<main class="w-full flex items-center justify-center">
    <div class="flex flex-col max-w-3xl">
        {@render children()}
    </div>
</main>
<Footer/>

<Background/>

