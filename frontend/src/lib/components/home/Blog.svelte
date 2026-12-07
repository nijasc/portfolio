<script lang="ts">
    import {m} from '#i18n';
    import Title from '#lib/components/common/Title.svelte';
    import {type BlogPost, IsoDateTime} from "#api"
    import {goto} from "$app/navigation";
    import {routes} from "#routes";

    const posts: BlogPost[] = [
        {
            title: m.blogWhyKtorSvelteIs(),
            description: m.blogReadAboutWhyKtor(),
            thumbnailUrl: "/projects/ktor-svelte/thumbnail.svg",
            id: "ktor-svelte",
            publishedAt: IsoDateTime.now()
        },
        {
            title: m.blogWhyKtorSvelteIs(),
            description: m.blogReadAboutWhyKtor(),
            thumbnailUrl: "/projects/ktor-svelte/image-0.png",
            id: "ktor-svelte",
            publishedAt: IsoDateTime.now()
        }
    ]
</script>

<section id="blog" class="nav-safe flex flex-col">
    <Title index={8}>{m.blog()}</Title>
    <span class="text-center mb-8 text-lg text-base-content/80 w-full">{m.blogIReallyLikeTo()}</span>
    <div class="grid grid-cols-2 grid-rows-1 gap-4">
        {#each posts as post (post)}
            <div role="button" onclick={() => {goto(routes.blogId({id: post.id}))}}
                 class="flex cursor-pointer rounded-box bg-base-200/40 border border-base-300 shadow w-full h-full flex-col space-y-2">
                <img src={post.thumbnailUrl} alt={post.title + " thumbnail"}
                     class="object-cover object-top-left h-64 w-full rounded-t-box">
                <div class="p-4 flex flex-col space-y-2">
                    <span class="text-lg">{post.title}</span>
                    <span>{post.description}</span>
                </div>
            </div>
        {/each}
    </div>
</section>
